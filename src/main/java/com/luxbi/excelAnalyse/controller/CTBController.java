package com.luxbi.excelAnalyse.controller;

import com.luxbi.excelAnalyse.bean.ctb.config.CTBConfigTable;
import com.luxbi.excelAnalyse.bean.ctb.config.CTBOperatorLog;
import com.luxbi.excelAnalyse.service.ctb.config.CTBConfigTableService;
import com.luxbi.excelAnalyse.service.ctb.config.CTBOperatorService;
import com.luxbi.excelAnalyse.service.ctb.result.CTBService;
import com.luxbi.excelAnalyse.service.ctb.storage.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/api/ctb")
public class CTBController {
    @Autowired
    private CTBConfigTableService ctbConfigTableService;
    @Autowired
    private CTBService ctbService;
    @Autowired
    private FileStorageService fileStorageService;

    @Autowired
    private CTBOperatorService ctbOperatorService;

    // 获取最大 config_version
    @GetMapping("/maxVersion")
    public CTBConfigTable getMaxConfigVersion() {
        return ctbConfigTableService.getMaxConfigVersion();
    }




    @PostMapping("/process")
    public ResponseEntity<Map<String, Object>> processConfig(@RequestBody CTBConfigTable configTable ) throws FileNotFoundException {
        /**
         * 保存配置文件，处理excel数据
         * @param configRequest JSON 数据传输对象
         * @return 返回处理结果
         */
        Map<String, Object> response = new HashMap<>();
        try {
            // 获取配置请求数据
            String fileName = configTable.getFileName();
            String configVersionValue = configTable.getConfigVersion();
            int startVersionRow = configTable.getStartVersionRow();
            String startVersionColumn = configTable.getStartVersionColumn();
            String startColumn = configTable.getStartValueColumn();
            String endColumn = configTable.getEndValueColumn();
            String employeeId = configTable.getEmployeeId();

            // 获取当前时间
            String configVersion = (configVersionValue != null && !configVersionValue.isEmpty()) ? configVersionValue : new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

            // 初始化 ctbConfigTable 对象
            CTBConfigTable ctbConfigTable = new CTBConfigTable();
            ctbConfigTable.setConfigVersion(configVersion);
            ctbConfigTable.setFileName(fileName);  // 从请求中获取 fileName
            ctbConfigTable.setStartVersionRow(startVersionRow);
            ctbConfigTable.setStartVersionColumn(startVersionColumn);
            ctbConfigTable.setStartValueColumn(startColumn);
            ctbConfigTable.setEndValueColumn(endColumn);
            ctbConfigTable.setEmployeeId(employeeId);

            // 输出用于调试
            System.out.println("开始处理配置：" + ctbConfigTable);

            // 保存配置版本
            ctbConfigTableService.saveConfigVersion(ctbConfigTable);

            // 调用 ctbService 处理 Excel 文件
            ctbService.processAndSaveCTB(configVersion, fileName, startVersionRow, startVersionColumn, startColumn, endColumn);

            // 返回成功的响应
            response.put("status", "success");
            response.put("message", "文件"+fileName+"解析成功");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // 捕获异常并返回错误响应
            response.put("status", "error");
            response.put("message", "An error occurred: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * 上传文件接口
     * @param file 上传的文件
     * @return 返回上传结果，包括状态码和文件路径
     */
    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> uploadFile(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        // 存储文件并获取文件路径
        ArrayList<String> strings = fileStorageService.storeFile(file);

        // 返回成功的响应
        response.put("status", "success");
        response.put("message", "文件"+strings.get(0)+"上传成功");
        response.put("fileName",strings.get(0));
        response.put("configVersion",strings.get(1));
        System.out.println(response.get("status"));
        return ResponseEntity.ok(response);
    }

    @Value("${file.directory}")
    private String fileDirectory;

    /**
     * 获取指定目录下的所有文件
     *
     * @return 文件列表
     */
    // 根据 configVersion 和 fileName 模糊查询，查询条件为可选
    @GetMapping("/searchConfigCondition")
    public ResponseEntity<Map<String, Object>> searchFiles(
            @RequestParam(required = false) String configVersion,
            @RequestParam(required = false) String fileName,
            @RequestParam(defaultValue = "0") int page,  // 默认页码为 0
            @RequestParam(defaultValue = "10") int size) { // 默认每页显示 10 条数据

        // 返回分页数据
        Page<CTBConfigTable> resultPage = ctbConfigTableService.searchConfigVersionAndFileNames(configVersion, fileName, page, size);

        Map<String, Object> response = new HashMap<>();
        response.put("data", resultPage.getContent());  // 获取分页内容
        response.put("totalCount", resultPage.getTotalElements());  // 获取总记录数
        response.put("page", page);
        response.put("size", size);
        response.put("totalPages", resultPage.getTotalPages());  // 获取总页数

        return ResponseEntity.ok(response);
    }


    /**
     * 获取指定目录下的所有文件
     *
     * @return 文件列表
     */
    // 根据 configVersion 和 fileName 模糊查询，查询条件为可选
    @GetMapping("/searchOperator")
    public ResponseEntity<Map<String, Object>> searchOperatorLog(
            @RequestParam(required = false) String customerModel,
            @RequestParam(required = false) String fileName,
            @RequestParam(defaultValue = "0") int page,  // 默认页码为 0
            @RequestParam(defaultValue = "10") int size) { // 默认每页显示 10 条数据

        // 返回分页数据
        Page<CTBOperatorLog> resultPage = ctbOperatorService.searchConfigVersionAndFileNames(customerModel, fileName, page, size);

        Map<String, Object> response = new HashMap<>();
        response.put("data", resultPage.getContent());  // 获取分页内容
        response.put("totalCount", resultPage.getTotalElements());  // 获取总记录数
        response.put("page", page);
        response.put("size", size);
        response.put("totalPages", resultPage.getTotalPages());  // 获取总页数

        return ResponseEntity.ok(response);
    }


    @GetMapping("/fileList")
    public ResponseEntity<List<String>> listFiles() {
        File directory = new File(fileDirectory);
        if (!directory.exists() || !directory.isDirectory()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        String[] files = directory.list((dir, name) -> new File(dir, name).isFile());
        if (files == null || files.length == 0) {
            return ResponseEntity.ok(Collections.emptyList());
        }

        return ResponseEntity.ok(Arrays.asList(files));
    }

    /**
     * 下载指定文件
     *
     * @param fileName 文件名
     * @param response HttpServletResponse
     */
    @GetMapping("/download")
    public void downloadFile(@RequestParam String fileName, HttpServletResponse response) {
        Path filePath = Paths.get(fileDirectory, fileName).normalize();

        if (!Files.exists(filePath) || !Files.isRegularFile(filePath)) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=" + fileName);

        try (InputStream inputStream = Files.newInputStream(filePath);
             OutputStream outputStream = response.getOutputStream()) {

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            /*
             * 如果文件不存在，则返回 404 错误。
             * 如果发生内部错误，返回 500 错误。
             * */
            outputStream.flush();
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

}
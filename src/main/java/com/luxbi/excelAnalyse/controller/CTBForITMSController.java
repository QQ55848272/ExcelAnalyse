package com.luxbi.excelAnalyse.controller;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/itms")
public class CTBForITMSController {
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("emp_no") String empNo,
            @RequestParam("file_class") String fileClass
    ) throws IOException {

        // 拼接目标 URL（含 query 参数）
        String targetUrl = "https://ops-insight.luxsan-ict.com/api/itms_01_api_01_common_01_system/Post_Files" +
                "?emp_no=" + URLEncoder.encode(empNo, "UTF-8") +
                "&file_class=" + URLEncoder.encode(fileClass, "UTF-8");

        // 创建 HttpHeaders，设置 multipart/form-data 以及自定义头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("operator", empNo);
        headers.set("menu_id", empNo);

        // 构建请求体（multipart/form-data）
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new MultipartInputStreamFileResource(file.getInputStream(), file.getOriginalFilename()));

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        // 发起请求
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.postForEntity(targetUrl, requestEntity, String.class);

        // 将结果返回给前端
        return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
    }

    // 工具类：封装 MultipartFile 为 Resource
    static class MultipartInputStreamFileResource extends InputStreamResource {
        private final String filename;

        public MultipartInputStreamFileResource(InputStream inputStream, String filename) {
            super(inputStream);
            this.filename = filename;
        }

        @Override
        public String getFilename() {
            return filename;
        }

        @Override
        public long contentLength() {
            return -1; // 避免多次读取 InputStream
        }
    }
}

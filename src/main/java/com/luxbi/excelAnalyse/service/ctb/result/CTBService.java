package com.luxbi.excelAnalyse.service.ctb.result;

import com.luxbi.excelAnalyse.bean.ctb.entity.*;
import com.luxbi.excelAnalyse.utils.ExcelFunction;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CTBService {
    @Autowired
    private ExcelFunction excelFunction;
    @Autowired
    private SaveCTBTableService saveCtbTableService;
    @Autowired
    private CTBTimeColumnFunction ctbTimeColumnFunction;
    @Autowired
    private CTBValueRowColumnFunction ctbValueRowColumnFunction;
    @Autowired
    private CTBCategoryColumnFunction ctbCategoryColumnFunction;
    @Autowired
    private CTBVersionColumnFunction ctbVersionColumnFunction;
    @Value("${file.upload-dir}")
    private String uploadDir;


    public void processAndSaveCTB(String configVersionValue, String filename, int startVersionRow, String startVersionColumn, String startColumn, String endColumn) throws FileNotFoundException {
        //本地
//        String filePath = uploadDir + '\\' + filename;
        //服务器
//        String filePath = uploadDir + '/' + filename;
        String filePath = Paths.get(uploadDir).resolve(filename).toString();
        System.out.println(filePath);
        int startRowIndex = startVersionRow + 2;
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);

            int endRowIndex = sheet.getLastRowNum();
            int startVersionColumnIndex = excelFunction.columnLetterToIndex(startVersionColumn);
            int startVersionRowIndex = startVersionRow - 1;
            int startColumnIndex = excelFunction.columnLetterToIndex(startColumn);
            int endColumnIndex = excelFunction.columnLetterToIndex(endColumn);

            // 调用 mpsFunction 方法，生成数据
            List<ResultCTBTable> resultCtbTables = resultCTBTableList(configVersionValue, filePath, startRowIndex, endRowIndex, startVersionColumnIndex, startVersionRowIndex, startColumnIndex, endColumnIndex);
            System.out.println(resultCtbTables);
            // 调用 CTBTableService 的 saveAll 方法保存到数据库
            saveCtbTableService.saveAll(resultCtbTables);
            // 返回已完成的 CompletableFuture
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<ResultCTBTable> resultCTBTableList(String configVersionValue, String filePath, int startRowIndex, int endRowIndex,
                                                   int startVersionColumnIndex, int startVersionRowIndex,
                                                   int startColumnIndex, int endColumnIndex) {
        // 获取各类数据
        List<CTBCategoryColumnTable> categoryData = ctbCategoryColumnFunction.getColumnDataByMPS(filePath, startRowIndex);
        CTBVersionColumnTable versionData = ctbVersionColumnFunction.getVersionData(filePath, startVersionColumnIndex, startVersionRowIndex);
        List<CTBTimeColumnTable> timeData = ctbTimeColumnFunction.getCTBTimeColumnData(filePath, startColumnIndex, endColumnIndex, startVersionRowIndex);
        List<CTBValueRowColumnTable> valueData = ctbValueRowColumnFunction.ctbValueRowColumnFunctions(filePath, startRowIndex, endRowIndex, startColumnIndex, endColumnIndex);

        // 使用 Map 优化查找效率
        Map<Integer, Map<Integer, CTBValueRowColumnTable>> valueDataMap = createValueDataMap(valueData);

        // 组装结果
        List<ResultCTBTable> resultCTBTableList = new ArrayList<>();
        for (CTBCategoryColumnTable category : categoryData) {
            for (CTBTimeColumnTable time : timeData) {
                CTBValueRowColumnTable matchedValue = getMatchingValue(category, time, valueDataMap);
                if (matchedValue != null) {
                    ResultCTBTable result = buildResult(configVersionValue, versionData, category, time, matchedValue);
                    resultCTBTableList.add(result);
                }
            }
        }
        return resultCTBTableList;
    }

    // 构建 Map 以加速查找
    private Map<Integer, Map<Integer, CTBValueRowColumnTable>> createValueDataMap(List<CTBValueRowColumnTable> valueData) {
        Map<Integer, Map<Integer, CTBValueRowColumnTable>> map = new HashMap<>();
        for (CTBValueRowColumnTable value : valueData) {
            map.computeIfAbsent(value.getValueRowIndex(), k -> new HashMap<>())
                    .put(value.getValueColumnIndex(), value);
        }
        return map;
    }

    // 获取匹配的值
    private CTBValueRowColumnTable getMatchingValue(CTBCategoryColumnTable category, CTBTimeColumnTable time,
                                                    Map<Integer, Map<Integer, CTBValueRowColumnTable>> valueDataMap) {
        Map<Integer, CTBValueRowColumnTable> rowMap = valueDataMap.get(category.getRowNumber());
        if (rowMap != null) {
            return rowMap.get(time.getColumnIndex());
        }
        return null;
    }

    // 构建结果对象
    private ResultCTBTable buildResult(String configVersionValue, CTBVersionColumnTable version, CTBCategoryColumnTable category,
                                       CTBTimeColumnTable time, CTBValueRowColumnTable value) {
        ResultCTBTable result = new ResultCTBTable();
        result.setConfigVersion(configVersionValue);
        result.setSite(version.getSite());
        result.setProjectName(version.getProjectName());
        result.setVersion(version.getVersion());
        result.setCustomerModel(category.getProgram());
        result.setCategory(category.getCategory());
        result.setCommodity(category.getCommodity());
        result.setConfig(category.getConfig());
        result.setCTBMonthWeek(time.getCTBMonthWeek());
        result.setCTBWeek(time.getCTBWeek());
        result.setCTBDate(time.getCTBDate());
        result.setCTBQuantity(value.getValue());
        return result;
    }
}

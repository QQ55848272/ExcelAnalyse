package com.luxbi.excelAnalyse.service.ctb.result;

import com.luxbi.excelAnalyse.bean.ctb.entity.CTBVersionColumnTable;
import com.luxbi.excelAnalyse.utils.ExcelFunction;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class CTBVersionColumnFunction {
    @Autowired
    private  CTBVersionColumnTable versionTable;

    @Autowired
    private ExcelFunction excelFunction;

    public CTBVersionColumnTable getVersionData(String filePath, int versionColumnIndex, int startRowIndex) {
        /*
         * 获取projectName， site ,version 值
         * */
        try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0); // 获取第一个工作表
            int indexSiteRow = startRowIndex+1;
            int indexVersionRow = startRowIndex + 2;
            Cell projectNameCell = sheet.getRow(startRowIndex).getCell(versionColumnIndex);
            Cell siteCell = sheet.getRow(indexSiteRow).getCell(versionColumnIndex);
            Cell versionCell = sheet.getRow(indexVersionRow).getCell(versionColumnIndex);
            String projectNameValue = projectNameCell != null ? excelFunction.getCellValue(projectNameCell).trim() : "";
            String siteValue = siteCell != null ? excelFunction.getCellValue(siteCell).trim() : "";
            String versionValue = versionCell != null ? excelFunction.getCellValue(versionCell).trim() : "";
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(versionValue, formatter);
            if (!projectNameValue.isEmpty() && !siteValue.isEmpty() && !versionValue.isEmpty()) {
                versionTable.setProjectName(projectNameValue);
                versionTable.setSite(siteValue);
                versionTable.setVersion(localDate);
            } else {
                versionTable.setProjectName("填报错误");
                versionTable.setSite("填报错误");
                versionTable.setVersion(null);
            }
            System.out.println("版本"+versionTable);
            return versionTable;
            // 从 startRow 开始读取接下来的startRow行
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }




}

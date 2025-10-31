package com.luxbi.excelAnalyse.service.ctb.result;
import com.luxbi.excelAnalyse.bean.ctb.entity.CTBCategoryColumnTable;
import com.luxbi.excelAnalyse.utils.ExcelFunction;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CTBCategoryColumnFunction {
    @Autowired
    private ExcelFunction excelFunction;
    private static final String dmdTag = "DMD TAG";
    private static final String measure = "MEASURE";
    private static final String program = "Program";
    private static final String partTag = "PART TAG";

    public List<CTBCategoryColumnTable> getColumnDataByMPS(String filePath, int categoryRowIndex) {
        /**
         * category为 MPS
         * category为 INPUT
         * category为 "SUPPLY(config)"
         * 获取指定标头行名称下的数据
         */

        List<CTBCategoryColumnTable> result = new ArrayList<>();
        int tagColumnIndex = -1;
        int measureColumnIndex = -1;
        int programColumnIndex = -1;
        int partTagColumnIndex = -1;

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // 获取第一个工作表
            Row headerRow = sheet.getRow(categoryRowIndex); // 获取表头行

            // 确定标头名称对应的列索引
           /* String dmdTag = "DMD TAG";
            String measure = "MEASURE";
            String program = "Program";
            String partTag = "PART TAG";*/

            if (headerRow != null) {
                for (Cell cell : headerRow) {
                    if (dmdTag.equals(excelFunction.getCellValue(cell))) {
                        tagColumnIndex = cell.getColumnIndex();
                    }
                    if (measure.equals(excelFunction.getCellValue(cell))) {
                        measureColumnIndex = cell.getColumnIndex();
                    }

                    if (program.equals(excelFunction.getCellValue(cell))) {
                        programColumnIndex = cell.getColumnIndex();
                    }
                    if (partTag.equals(excelFunction.getCellValue(cell))) {
                        partTagColumnIndex = cell.getColumnIndex();
                    }
                }
            }

            if (tagColumnIndex == -1 || measureColumnIndex == -1 || programColumnIndex == -1|| partTagColumnIndex == -1) {
                System.err.println("Header not found: " + dmdTag + " or " + measure + " or " + program);
                return result; // 返回空列表
            }
            System.out.println("遍历行号："+sheet.getLastRowNum());
            // 遍历标头以下的所有行，获取对应列的数据
            for (int i = categoryRowIndex + 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                // 获取 tag 列数据
                Cell tagCell = row.getCell(tagColumnIndex);
                Cell measureCell = row.getCell(measureColumnIndex);
                Cell programCell = row.getCell(programColumnIndex);
                Cell partTagCell = row.getCell(partTagColumnIndex);
                String tagValue = tagCell != null ? excelFunction.getCellValue(tagCell).trim() : "";
                String measureValue = measureCell != null ? excelFunction.getCellValue(measureCell).trim() : "";
                String programValue = programCell != null ? excelFunction.getCellValue(programCell).trim() : "";
                String partTagValue = (partTagCell != null && !partTagCell.getStringCellValue().isEmpty()) ? excelFunction.getCellValue(partTagCell).trim() : "/";
                System.out.println(partTagValue);
                if (!tagValue.isEmpty() && !tagValue.equals("/") && measureValue.equals("MPS + AC NB")&& !programValue.isEmpty()) {
                    CTBCategoryColumnTable data = new CTBCategoryColumnTable();
                    data.setConfig(tagValue);
                    data.setCategory("MPS");
                    data.setProgram(programValue);
                    data.setCommodity(partTagValue);
                    data.setRowNumber(i);
                    result.add(data);
                    System.out.println("添加MPS列"+data);
                } else if (!tagValue.isEmpty() && !tagValue.equals("/") && measureValue.equals("FATP INPUT")&& !programValue.isEmpty()){
                    CTBCategoryColumnTable data = new CTBCategoryColumnTable();
                    data.setConfig(tagValue);
                    data.setCategory("INPUT");
                    data.setProgram(programValue);
                    data.setCommodity(partTagValue);
                    data.setRowNumber(i);
                    result.add(data);
                    System.out.println("添加Input列"+data);
                } else if  (!tagValue.isEmpty() && !tagValue.equals("/") && measureValue.equals("FATP CUM SUPPLY")&& !programValue.isEmpty()){
                    CTBCategoryColumnTable data = new CTBCategoryColumnTable();
                    data.setConfig(tagValue);
                    data.setCategory("SUPPLY(config)");
                    data.setProgram(programValue);
                    data.setCommodity(partTagValue);
                    data.setRowNumber(i);
                    result.add(data);
                    System.out.println("SUPPLY(config)"+data);
                } else if (!tagValue.isEmpty() && !tagValue.equals("/") && measureValue.equals("AC NB")&& !programValue.isEmpty()) {
                    CTBCategoryColumnTable data = new CTBCategoryColumnTable();
                    data.setConfig(tagValue);
                    data.setCategory("AC");
                    data.setProgram(programValue);
                    data.setCommodity(partTagValue);
                    data.setRowNumber(i);
                    result.add(data);
                    System.out.println("添加MPS列"+data);
                } else if (!tagValue.isEmpty() && !tagValue.equals("/") && measureValue.equals("MPS")&& !programValue.isEmpty()) {
                    CTBCategoryColumnTable data = new CTBCategoryColumnTable();
                    data.setConfig(tagValue);
                    data.setCategory("MPS(N-AC)");
                    data.setProgram(programValue);
                    data.setCommodity(partTagValue);
                    data.setRowNumber(i);
                    result.add(data);
                    System.out.println("添加MPS列"+data);
                }
            }

            for (int i = categoryRowIndex + 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                // 获取 tag 列数据
                Cell tagCell = row.getCell(tagColumnIndex);
                Cell measureCell = row.getCell(measureColumnIndex);
                Cell programCell = row.getCell(programColumnIndex);
                Cell partTagCell = row.getCell(partTagColumnIndex);
                String tagValue = tagCell != null ? excelFunction.getCellValue(tagCell).trim() : "";
                String measureValue = measureCell != null ? excelFunction.getCellValue(measureCell).trim() : "";
                String programValue = programCell != null ? excelFunction.getCellValue(programCell).trim() : "";
                String partTagValue = partTagCell != null ? excelFunction.getCellValue(partTagCell).trim() : "";
                if (!tagValue.isEmpty() && !tagValue.equals("/") && measureValue.equals("FATP CUM SUPPLY")&& !programValue.isEmpty() && !partTagValue.isEmpty() &&  !partTagValue.equals("/")) {
                    CTBCategoryColumnTable data = new CTBCategoryColumnTable();
                    data.setConfig(tagValue);
                    data.setCategory("SUPPLY(commodity)");
                    /*data.setProgram(excelFunction.getCellValue(programCell));*/
                    data.setProgram(programValue);
                    data.setCommodity(partTagValue);
                    data.setRowNumber(i);
                    result.add(data);
                    System.out.println(data);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + e.getMessage());
        }

        return result;
    }



   /* public List<CTBCategoryColumnTable> getColumnDataByConfig(String filePath, int headerRowIndex) {
        *//**
         * category为 "SUPPLY(commodity)"
         * 获取指定标头行名称下的数据
         *//*

        List<CTBCategoryColumnTable> result = new ArrayList<>();
        int tagColumnIndex = -1;
        int measureColumnIndex = -1;
        int programColumnIndex = -1;
        int partTagColumnIndex = -1;

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0); // 获取第一个工作表
            Row headerRow = sheet.getRow(headerRowIndex - 1); // 获取表头行
            System.out.println("获取到表");
            // 确定标头名称对应的列索引
            String dmdTag = "DMD TAG";
            String measure = "MEASURE";
            String program = "Program";
            String partTag = "PART TAG";

            if (headerRow != null) {
                for (Cell cell : headerRow) {
                    if (dmdTag.equals(excelFunction.getCellValue(cell))) {
                        tagColumnIndex = cell.getColumnIndex();
                    }
                    if (measure.equals(excelFunction.getCellValue(cell))) {
                        measureColumnIndex = cell.getColumnIndex();
                    }

                    if (program.equals(excelFunction.getCellValue(cell))) {
                        programColumnIndex = cell.getColumnIndex();
                    }
                    if (partTag.equals(excelFunction.getCellValue(cell))) {
                        partTagColumnIndex = cell.getColumnIndex();
                    }
                }

            }

            if (tagColumnIndex == -1 || measureColumnIndex == -1 || programColumnIndex == -1) {
                System.err.println("Header not found: " + dmdTag + " or " + measure + " or " + program);
                return result; // 返回空列表
            }
            System.out.println("遍历行号："+sheet.getLastRowNum());
            // 遍历标头以下的所有行，获取对应列的数据
            for (int i = headerRowIndex + 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                // 获取 tag 列数据
                Cell tagCell = row.getCell(tagColumnIndex);
                Cell measureCell = row.getCell(measureColumnIndex);
                Cell programCell = row.getCell(programColumnIndex);
                Cell partTagCell = row.getCell(partTagColumnIndex);
                String tagValue = tagCell != null ? excelFunction.getCellValue(tagCell).trim() : "";
                String measureValue = measureCell != null ? excelFunction.getCellValue(measureCell).trim() : "";
                String programValue = programCell != null ? excelFunction.getCellValue(programCell).trim() : "";
                String partTagValue = partTagCell != null ? excelFunction.getCellValue(partTagCell).trim() : "";
                System.out.println(partTagValue);
                if (!tagValue.isEmpty() && !tagValue.equals("/") && measureValue.equals("FATP CUM SUPPLY")&& !programValue.isEmpty() && !partTagValue.isEmpty() &&  !partTagValue.equals("/")) {
                    CTBCategoryColumnTable data = new CTBCategoryColumnTable();
                    data.setConfig(excelFunction.getCellValue(tagCell));
                    data.setCategory("SUPPLY(commodity)");
                    data.setProgram(excelFunction.getCellValue(programCell));
                    data.setCommodity(partTagValue);
                    data.setRowNumber(i);
                    result.add(data);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + e.getMessage());
        }

        return result;
    }*/


}

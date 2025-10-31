package com.luxbi.excelAnalyse.service.ctb.result;


import com.luxbi.excelAnalyse.bean.ctb.entity.CTBTimeColumnTable;
import com.luxbi.excelAnalyse.utils.ExcelFunction;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class CTBTimeColumnFunction {
    @Autowired
    private ExcelFunction excelFunction;

    public List<CTBTimeColumnTable> getCTBTimeColumnData(String filePath, int startColumnIndex, int endColumnIndex, int startVersionRowIndex) {
        List<CTBTimeColumnTable> result = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0); // 获取第一个工作表
            for (int i = startColumnIndex; i <= endColumnIndex; i++) {
                CTBTimeColumnTable valueTale = new CTBTimeColumnTable();
                Row CTBMonthWeekRow = sheet.getRow(startVersionRowIndex);
                if (CTBMonthWeekRow != null) {
                    Cell cell = CTBMonthWeekRow.getCell(i); // 获取指定列
//                    System.out.println("Row " + (startRowIndex - 1) + ": " + (cell == null ? "EMPTY" : cell.toString()));
                    if (cell != null) {
                        valueTale.setCTBMonthWeek(cell.getStringCellValue()); // 读取单元格的值
                    } else {
                        valueTale.setCTBMonthWeek(""); // 如果单元格为空，添加空字符串
                    }
                } else {
                    valueTale.setCTBMonthWeek(""); // 如果行为空，添加空字符串
                }

                Row CTBDateRow = sheet.getRow(startVersionRowIndex+1);
                if (CTBDateRow != null) {
                    Cell cell = CTBDateRow.getCell(i); // 获取指定列
//                    System.out.println("Row " + startRowIndex + ": " + (cell == null ? "EMPTY" : cell.toString()));
                    if (cell != null) {
                        String cellValue = excelFunction.getCellValue(cell);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                        LocalDate localDate = LocalDate.parse(cellValue, formatter);
                        valueTale.setCTBDate(localDate); // 读取单元格的值
                    } else {
                        valueTale.setCTBDate(null); // 如果单元格为空，添加空字符串
                    }
                } else {
                    valueTale.setCTBDate(null); // 如果行为空，添加空字符串
                }

                Row CTBWeekRow = sheet.getRow(startVersionRowIndex + 2);
                if (CTBWeekRow != null) {
                    Cell cell = CTBWeekRow.getCell(i); // 获取指定列
//                    System.out.println("Row " + (startRowIndex + 1) + ": " + (cell == null ? "EMPTY" : cell.toString()));
                    if (cell != null) {
                        valueTale.setCTBWeek(cell.getStringCellValue()); // 读取单元格的值
                    } else {
                        valueTale.setCTBWeek(""); // 如果单元格为空，添加空字符串
                    }
                } else {
                    valueTale.setCTBWeek(""); // 如果行为空，添加空字符串
                }
                valueTale.setColumnIndex(i);

                result.add(valueTale);
            }

        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + e.getMessage());
        }
        System.out.println("时间列"+result);

        return result;
    }
}

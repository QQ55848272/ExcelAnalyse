package com.luxbi.excelAnalyse.service.ctb.result;

import com.luxbi.excelAnalyse.bean.ctb.entity.CTBValueRowColumnTable;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CTBValueRowColumnFunction {
    public List<CTBValueRowColumnTable> ctbValueRowColumnFunctions(
            String filePath,
            int startRowIndex,
            int endRowIndex,
            int startColumnIndex,
            int endColumnIndex) {

        List<CTBValueRowColumnTable> valueList = new ArrayList<>();

        // 只打开一次文件
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);

            // 遍历指定的行列区域
            for (int i = startRowIndex; i <= endRowIndex; i++) {
                for (int j = startColumnIndex; j <= endColumnIndex; j++) {
                    try {
                        // 获取当前单元格的数值
                        double numericCellValue = sheet.getRow(i).getCell(j).getNumericCellValue();

                        // 创建并填充 CTBValueRowColumnTable 对象
                        CTBValueRowColumnTable ctbValueRowColumnTable = new CTBValueRowColumnTable();
                        ctbValueRowColumnTable.setValueRowIndex(i); // 当前行索引
                        ctbValueRowColumnTable.setValueColumnIndex(j); // 当前列索引
                        ctbValueRowColumnTable.setValue(numericCellValue);

                        // 将数据添加到结果列表
                        valueList.add(ctbValueRowColumnTable);
                    } catch (Exception e) {
                        System.err.println("Error reading cell at row " + i + ", column " + j + ": " + e.getMessage());
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + e.getMessage());
        }

        // 返回收集到的数据
        System.out.println("Values: " + valueList);
        return valueList;
    }
}

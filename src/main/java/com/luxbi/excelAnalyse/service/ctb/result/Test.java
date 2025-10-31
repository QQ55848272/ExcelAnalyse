package com.luxbi.excelAnalyse.service.ctb.result;

import com.luxbi.excelAnalyse.bean.ctb.entity.CTBCategoryColumnTable;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        String path="D:\\uploads\\X8 CTB_0114v1.xlsx";
        CTBCategoryColumnFunction ctbCategoryColumnFunction = new CTBCategoryColumnFunction();
        List<CTBCategoryColumnTable> columnDataByConfig1 = ctbCategoryColumnFunction.getColumnDataByMPS(path,4);
        columnDataByConfig1.forEach(System.out::println);
    }
}

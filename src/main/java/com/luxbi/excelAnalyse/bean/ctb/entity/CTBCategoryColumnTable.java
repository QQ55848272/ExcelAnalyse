package com.luxbi.excelAnalyse.bean.ctb.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CTBCategoryColumnTable {
    private String config;
    private String program;
    private String category;
    private String commodity;
    private Integer rowNumber;
}

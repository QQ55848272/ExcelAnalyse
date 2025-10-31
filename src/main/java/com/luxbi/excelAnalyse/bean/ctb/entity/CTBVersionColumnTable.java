package com.luxbi.excelAnalyse.bean.ctb.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
@Repository
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CTBVersionColumnTable {
    private String projectName;
    private String site;
    private LocalDate version;
}

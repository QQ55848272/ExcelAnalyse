package com.luxbi.excelAnalyse.bean.ctb.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CTBValueRowColumnTable {
    private Integer valueRowIndex;
    private Integer valueColumnIndex;
    private Double value;
}

package com.luxbi.excelAnalyse.bean.ctb.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "v_ods_mpm_daily_ctb_config_log", schema = "lzbi")
public class CTBOperatorLog {

    @Column(name = "site", nullable = false)
    private String site;
    @Column(name = "customer_model", nullable = false)
    private String customerModel;
    @Id
    @Column(name = "file_name", nullable = false)
    String fileName;
    @Column(name = "version_row", nullable = false)
    int startVersionRow;
    @Column(name = "version_column", nullable = false)
    String startVersionColumn;
    @Column(name = "value_start_column", nullable = false)
    String startValueColumn;
    @Column(name = "value_end_column", nullable = false)
    String endValueColumn;
    @Column(name = "create_by", nullable = false)
    String createBy;
}

package com.luxbi.excelAnalyse.bean.ctb.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Repository
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ods_mpm_daily_ctb_config", schema = "lzbi")
public class CTBConfigTable {
    @Id
    @Column(name = "config_version", nullable = false)
    private String configVersion;  // 配置版本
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
    String employeeId;
}

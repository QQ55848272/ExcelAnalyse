package com.luxbi.excelAnalyse.bean.ctb.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Repository
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "ods_mpm_daily_ctb",schema ="lzbi")
@IdClass(CompositeKey.class)
public class ResultCTBTable {
    @Id
    @Column(name = "config_version")
    private String configVersion;
    @Id
    @Column(name = "project_name")
    private String projectName;
    @Id
    private String site;
    @Id
    private String customerModel;
    @Id
    @Column(name="ctb_version")
    private LocalDate version;
    @Id
    private String category;
    @Id
    private String config;
    @Id
    private String commodity;
    @Id
    @Column(name = "ctb_month_week")
    private String CTBMonthWeek;
    @Id
    @Column(name = "ctb_date")  // 如果数据库中的列名是 "ctb_date" 而不是 "ctbDate"
//    @Temporal(TemporalType.DATE)  //如果必须使用 java.util.Date，可以通过 @Temporal 注解指定日期类型
    private LocalDate CTBDate;
    @Id
    @Column(name = "ctb_week")  // 如果数据库中的列名是 "ctb_date" 而不是 "ctbDate"
    private String CTBWeek;

    @Column(name = "ctb_quantity")
    private Double CTBQuantity;


    // 重写 equals() 和 hashCode() 方法

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResultCTBTable that = (ResultCTBTable) o;
        return Objects.equals(configVersion, that.configVersion) &&
                Objects.equals(projectName, that.projectName) &&
                Objects.equals(site, that.site) &&
                Objects.equals(customerModel, that.customerModel) &&
                Objects.equals(version, that.version) &&
                Objects.equals(category, that.category) &&
                Objects.equals(config, that.config) &&
                Objects.equals(commodity, that.commodity) &&
                Objects.equals(CTBMonthWeek, that.CTBMonthWeek) &&
                Objects.equals(CTBDate, that.CTBDate) &&
                Objects.equals(CTBWeek, that.CTBWeek);
    }

    @Override
    public int hashCode() {
        return Objects.hash(configVersion,projectName, site, customerModel, version, category, config, commodity, CTBMonthWeek, CTBDate, CTBWeek);
    }

}

package com.luxbi.excelAnalyse.bean.ctb.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompositeKey implements Serializable {
    private String configVersion;
    private String projectName;
    private String site;
    private String customerModel;
    private LocalDate version;
    private String category;
    private String config;
    private String commodity;
    private String CTBMonthWeek;
    private LocalDate CTBDate;
    private String CTBWeek;
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CompositeKey that = (CompositeKey) o;
        return
                Objects.equals(configVersion, that.configVersion) &&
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

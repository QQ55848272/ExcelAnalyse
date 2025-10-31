package com.luxbi.excelAnalyse.service.ctb.result;

import com.luxbi.excelAnalyse.bean.ctb.entity.ResultCTBTable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SaveCTBTableService {

    @Autowired
    private EntityManager entityManager;

    @Transactional
    public void saveAll(List<ResultCTBTable> ctbDataList) {
        // 去重数据，确保每个记录的主键是唯一的

        Set<ResultCTBTable> uniqueCTBDataSet = new HashSet<>(ctbDataList);
        List<ResultCTBTable> uniqueCTBDataList = new ArrayList<>(uniqueCTBDataSet);

        StringBuilder sqlBuilder = new StringBuilder();

        // 拼接多条插入 SQL 语句
        sqlBuilder.append("INSERT INTO lzbi.ods_mpm_daily_ctb (config_version,project_name, site, customer_model, ctb_version, category, config, commodity, ctb_month_week, ctb_date, ctb_week, ctb_quantity) VALUES ");

        for (int i = 0; i < uniqueCTBDataList.size(); i++) {
            ResultCTBTable ctbData = uniqueCTBDataList.get(i);

            sqlBuilder.append("(")
                    .append("'").append(ctbData.getConfigVersion()).append("', ")
                    .append("'").append(ctbData.getProjectName()).append("', ")
                    .append("'").append(ctbData.getSite()).append("', ")
                    .append("'").append(ctbData.getCustomerModel()).append("', ")
                    .append("'").append(ctbData.getVersion()).append("', ")
                    .append("'").append(ctbData.getCategory()).append("', ")
                    .append("'").append(ctbData.getConfig()).append("', ")
                    .append("'").append(ctbData.getCommodity()).append("', ")
                    .append("'").append(ctbData.getCTBMonthWeek()).append("', ")
                    .append("'").append(ctbData.getCTBDate()).append("', ")
                    .append("'").append(ctbData.getCTBWeek()).append("', ")
                    .append(ctbData.getCTBQuantity())
                    .append(")");

            // 如果不是最后一条数据，添加逗号
            if (i < uniqueCTBDataList.size() - 1) {
                sqlBuilder.append(", ");
            }
        }

        sqlBuilder.append(" ON CONFLICT (config_version,project_name, site, customer_model, ctb_version, category, config, commodity, ctb_month_week, ctb_date, ctb_week) " +
                "DO UPDATE SET ctb_quantity = EXCLUDED.ctb_quantity");

        System.out.println(sqlBuilder.toString());
        // 执行批量插入或更新
        Query query = entityManager.createNativeQuery(sqlBuilder.toString());
        query.executeUpdate();
    }

}

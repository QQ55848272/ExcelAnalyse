package com.luxbi.excelAnalyse.repository.config;


import com.luxbi.excelAnalyse.bean.ctb.config.CTBConfigTable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CTBConfigTableRepository extends JpaRepository<CTBConfigTable, String> {

    // 自定义查询方法来查找最大的config_version
    // 查找最大的 config_version
    @Query(value = "SELECT config_version, file_name, version_column, version_row, value_start_column, value_end_column,create_by\n" +
            "FROM lzbi.ods_mpm_daily_ctb_config \n" +
            "order by config_version  desc\n" +
            "limit 1",nativeQuery = true)
    CTBConfigTable findTopByOrderByConfigVersionDesc();


    @Query(nativeQuery = true, value = "SELECT * FROM lzbi.ods_mpm_daily_ctb_config " +
            "WHERE (COALESCE(:configVersion, '') = '' OR config_version LIKE CONCAT('%', :configVersion, '%')) " +
            "AND (COALESCE(:fileName, '') = '' OR file_name LIKE CONCAT('%', :fileName, '%')) " +
            "ORDER BY config_version DESC")
    Page<CTBConfigTable> findByConfigVersionAndFileName(@Param("configVersion") String configVersion, @Param("fileName") String fileName, Pageable pageable);

}

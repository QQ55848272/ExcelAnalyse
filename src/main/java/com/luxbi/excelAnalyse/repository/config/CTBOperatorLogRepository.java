package com.luxbi.excelAnalyse.repository.config;
import com.luxbi.excelAnalyse.bean.ctb.config.CTBOperatorLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CTBOperatorLogRepository extends JpaRepository<CTBOperatorLog, String> {
    @Query(nativeQuery = true, value = "SELECT * FROM lzbi.v_ods_mpm_daily_ctb_config_log " +
            "WHERE (COALESCE(:model, '') = '' OR customer_model LIKE CONCAT('%', :model, '%')) " +
            "AND (COALESCE(:fileName, '') = '' OR file_name LIKE CONCAT('%', :fileName, '%')) " +
            "ORDER BY file_name DESC")
    Page<CTBOperatorLog> findByModelAndFileName(@Param("model") String model, @Param("fileName") String fileName, Pageable pageable);
}

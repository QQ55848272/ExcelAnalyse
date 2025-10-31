package com.luxbi.excelAnalyse.service.ctb.config;

import com.luxbi.excelAnalyse.bean.ctb.config.CTBConfigTable;
import com.luxbi.excelAnalyse.bean.ctb.config.CTBOperatorLog;
import com.luxbi.excelAnalyse.repository.config.CTBOperatorLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CTBOperatorService {
    @Autowired
    private CTBOperatorLogRepository ctbOperatorLogRepository;
    //模糊查询上传文件版本和文件名
    public Page<CTBOperatorLog> searchConfigVersionAndFileNames(String model, String fileName, int page, int size) {
        // 处理 null 和空字符串，拼接 % 进行模糊查询
        String modelParam = (model != null && !model.trim().isEmpty()) ? model : null;
        String fileNameParam = (fileName != null && !fileName.trim().isEmpty()) ? fileName : null;
        Pageable pageable = PageRequest.of(page, size); // 创建分页对象
        return ctbOperatorLogRepository.findByModelAndFileName(modelParam, fileNameParam, pageable);
    }
}

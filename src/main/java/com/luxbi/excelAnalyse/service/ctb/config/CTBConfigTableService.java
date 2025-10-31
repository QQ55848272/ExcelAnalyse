package com.luxbi.excelAnalyse.service.ctb.config;

import com.luxbi.excelAnalyse.bean.ctb.config.CTBConfigTable;

import com.luxbi.excelAnalyse.repository.config.CTBConfigTableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CTBConfigTableService {
    @Autowired
    private CTBConfigTableRepository ctbConfigTableRepository;

    // 获取最大 config_version
    public CTBConfigTable getMaxConfigVersion() {
        return ctbConfigTableRepository.findTopByOrderByConfigVersionDesc();
    }

    // 保存配置版本
    public void saveConfigVersion(CTBConfigTable ctbConfigTable) {
        // 在数据库中保存 ConfigVersion 对象
        ctbConfigTableRepository.save(ctbConfigTable);
    }

   //模糊查询上传文件版本和文件名
   public Page<CTBConfigTable> searchConfigVersionAndFileNames(String configVersion, String fileName, int page, int size) {
       // 处理 null 和空字符串，拼接 % 进行模糊查询
       String configVersionParam = (configVersion != null && !configVersion.trim().isEmpty()) ? configVersion : null;
       System.out.println(configVersionParam);
       String fileNameParam = (fileName != null && !fileName.trim().isEmpty()) ? fileName : null;
       System.out.println(fileNameParam);
       Pageable pageable = PageRequest.of(page, size); // 创建分页对象
       return ctbConfigTableRepository.findByConfigVersionAndFileName(configVersionParam, fileNameParam, pageable);
   }
}

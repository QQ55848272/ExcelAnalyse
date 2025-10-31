package com.luxbi.excelAnalyse.service.ctb.storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    public ArrayList<String> storeFile(MultipartFile file) {
        try {
            // 确保上传目录存在
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 生成新的文件名：时间戳 + 原文件名
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            String originalFilename = file.getOriginalFilename();
            String newFilename = timestamp + "_" + originalFilename;

            // 将文件存储到指定目录
            Path filePath = uploadPath.resolve(newFilename);
            System.out.println(filePath);
            Files.write(filePath, file.getBytes());
            ArrayList<String> strings = new ArrayList<>();
            strings.add(newFilename);
            strings.add(timestamp);

            return strings;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file: " + e.getMessage(), e);
        }
    }

    // 获取所有文件
    public List<String> listAllFiles() {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                return new ArrayList<>(); // 如果目录不存在，返回空列表
            }

            List<String> fileList = new ArrayList<>();
            DirectoryStream<Path> directoryStream = Files.newDirectoryStream(uploadPath);

            for (Path path : directoryStream) {
                if (Files.isRegularFile(path)) {
                    fileList.add(path.toString());
                }
            }
            return fileList;
        } catch (IOException e) {
            throw new RuntimeException("Failed to list files: " + e.getMessage(), e);
        }
    }
}
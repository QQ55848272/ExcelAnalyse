package com.luxbi.excelAnalyse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class ExcelAnalyseApplication extends SpringBootServletInitializer {
    public static void main(String[] args) {
        SpringApplication.run(ExcelAnalyseApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(ExcelAnalyseApplication.class);
    }
}

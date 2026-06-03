package com.we.foodbook.config;

import com.we.foodbook.utils.PathUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
import java.nio.file.Path;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description TODO
 */
@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private FileUploadConfig fileUploadConfig;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uploadAbsolutePath = PathUtils.join(PathUtils.getProjectPath(),fileUploadConfig.getPath()) ;
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:"  + uploadAbsolutePath + File.separator)
                .setCachePeriod(3600);

        registry.addResourceHandler("/front/**")
                .addResourceLocations("classpath:/front/");

        registry.addResourceHandler("/admin/**")
                .addResourceLocations("classpath:/admin/");
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // 访问 /front 时默认返回 /front/index.html
        registry.addViewController("/front").setViewName("forward:/front/index.html");
    }

}

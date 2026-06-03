package com.we.foodbook.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.File;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description 文件上传配置
 */

@Data
@Configuration
@ConfigurationProperties(prefix = "file.upload")
public class FileUploadConfig {

    private String path;

    private String avatarAdmin;

    private String avatarUser;

    private String banner;

    private String ingredient;

    private String article;

}

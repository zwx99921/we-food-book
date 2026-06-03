package com.we.foodbook.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description JWT配置类
 */

@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {

    private String secret;

    private Long expiration;

    private String header;

    private String tokenPrefix;

}

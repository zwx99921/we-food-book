package com.we.foodbook;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Slf4j
@SpringBootApplication
public class FoodBookServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodBookServerApplication.class, args);
        log.debug("========================================");
        log.debug("   美食社区平台启动成功！");
        log.debug("   API文档地址: http://localhost:8080/doc.html");
        log.debug("   Druid监控: http://localhost:8080/druid");
        log.debug("========================================");
    }
}

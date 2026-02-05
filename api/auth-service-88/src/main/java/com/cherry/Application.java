package com.cherry;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author cherry
 */
@SpringBootApplication
@EnableDiscoveryClient
@MapperScan(basePackages = "com.cherry.mapper")
@Slf4j
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        log.info("启动类Application启动成功，端口号： {}", 8088);
    }
}

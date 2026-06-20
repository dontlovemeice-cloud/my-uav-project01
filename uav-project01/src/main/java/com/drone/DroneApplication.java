package com.drone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 无人机信息管理系统 - 启动类
 */
@SpringBootApplication
public class DroneApplication {

    public static void main(String[] args) {
        SpringApplication.run(DroneApplication.class, args);
        System.out.println("========================================");
        System.out.println("  无人机信息管理系统启动成功!");
        System.out.println("  访问地址: http://localhost:8080/drone");
        System.out.println("  Druid监控: http://localhost:8080/drone/druid");
        System.out.println("========================================");
    }
}

package com.drone.common.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis配置 - 扫描DAO接口
 */
@Configuration
@MapperScan("com.drone.dao")
public class MyBatisConfig {
}

-- 无人机信息管理系统数据库初始化脚本
-- 创建数据库（如果不存在）
-- CREATE DATABASE IF NOT EXISTS drone_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 无人机信息表
CREATE TABLE IF NOT EXISTS drone_info (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    drone_name  VARCHAR(100)  NOT NULL COMMENT '无人机名称',
    drone_model VARCHAR(100)  NOT NULL COMMENT '无人机型号',
    drone_type  VARCHAR(50)   NOT NULL COMMENT '无人机类型(多旋翼/固定翼/直升机/垂直起降)',
    max_flight_time  DOUBLE   COMMENT '最大飞行时间(分钟)',
    max_range        DOUBLE   COMMENT '最大航程(公里)',
    max_altitude     DOUBLE   COMMENT '最大飞行高度(米)',
    max_speed        DOUBLE   COMMENT '最大飞行速度(公里/小时)',
    max_payload      DOUBLE   COMMENT '最大载重(公斤)',
    weight           DOUBLE   COMMENT '机身重量(公斤)',
    wingspan         DOUBLE   COMMENT '翼展(米)',
    camera_type      VARCHAR(100)  COMMENT '相机类型',
    camera_resolution VARCHAR(50)  COMMENT '相机分辨率',
    battery_capacity  DOUBLE  COMMENT '电池容量(mAh)',
    control_distance  DOUBLE  COMMENT '控制距离(公里)',
    gps_support       TINYINT(1) DEFAULT 1 COMMENT '是否支持GPS(0-否,1-是)',
    obstacle_avoidance TINYINT(1) DEFAULT 0 COMMENT '是否支持避障(0-否,1-是)',
    waterproof_level  VARCHAR(20)  COMMENT '防水等级',
    manufacturer      VARCHAR(100) COMMENT '制造商',
    production_date   DATE         COMMENT '生产日期',
    price             DECIMAL(12,2) COMMENT '参考价格(元)',
    description       TEXT         COMMENT '无人机描述',
    image_url         VARCHAR(255) COMMENT '图片URL',
    status            VARCHAR(20)  DEFAULT 'ACTIVE' COMMENT '状态(ACTIVE-启用,INACTIVE-停用,MAINTENANCE-维护中)',
    create_time       DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time       DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_drone_name (drone_name),
    INDEX idx_drone_type (drone_type),
    INDEX idx_manufacturer (manufacturer),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='无人机信息表';

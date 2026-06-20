package com.drone.service;

import com.drone.dao.model.DroneQueryParam;
import com.drone.entity.DroneInfo;

import java.util.List;

/**
 * 无人机信息 Service 接口
 * 定义业务逻辑操作契约
 */
public interface DroneInfoService {

    /**
     * 根据ID查询无人机信息
     */
    DroneInfo getById(Long id);

    /**
     * 分页查询无人机信息列表
     */
    List<DroneInfo> list(DroneQueryParam param);

    /**
     * 统计符合条件的记录数
     */
    int count(DroneQueryParam param);

    /**
     * 查询所有无人机信息
     */
    List<DroneInfo> listAll();

    /**
     * 新增无人机信息
     */
    int add(DroneInfo droneInfo);

    /**
     * 修改无人机信息
     */
    int update(DroneInfo droneInfo);

    /**
     * 根据ID删除无人机信息
     */
    int deleteById(Long id);

    /**
     * 批量删除无人机信息
     */
    int deleteByIds(List<Long> ids);

    /**
     * 获取无人机类型列表(去重)
     */
    List<String> getDroneTypes();

    /**
     * 获取制造商列表(去重)
     */
    List<String> getManufacturers();
}

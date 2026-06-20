package com.drone.dao;

import com.drone.dao.model.DroneQueryParam;
import com.drone.entity.DroneInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 无人机信息 DAO 接口
 * 定义数据访问操作契约
 */
public interface DroneInfoDao {

    /**
     * 根据ID查询无人机信息
     */
    DroneInfo selectById(@Param("id") Long id);

    /**
     * 根据条件分页查询无人机信息列表
     */
    List<DroneInfo> selectList(DroneQueryParam param);

    /**
     * 统计符合条件的记录总数
     */
    int countList(DroneQueryParam param);

    /**
     * 查询所有无人机信息
     */
    List<DroneInfo> selectAll();

    /**
     * 插入无人机信息
     */
    int insert(DroneInfo droneInfo);

    /**
     * 更新无人机信息
     */
    int update(DroneInfo droneInfo);

    /**
     * 根据ID删除无人机信息
     */
    int deleteById(@Param("id") Long id);

    /**
     * 批量删除无人机信息
     */
    int deleteByIds(@Param("ids") List<Long> ids);

    /**
     * 根据名称模糊查询
     */
    List<DroneInfo> selectByName(@Param("droneName") String droneName);

    /**
     * 根据类型查询
     */
    List<DroneInfo> selectByType(@Param("droneType") String droneType);

    /**
     * 根据制造商查询
     */
    List<DroneInfo> selectByManufacturer(@Param("manufacturer") String manufacturer);
}

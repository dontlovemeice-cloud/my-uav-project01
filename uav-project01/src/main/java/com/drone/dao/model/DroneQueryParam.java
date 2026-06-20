package com.drone.dao.model;

import java.io.Serializable;

/**
 * 无人机查询参数封装
 */
public class DroneQueryParam implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 搜索关键词（匹配名称、型号、制造商） */
    private String keyword;

    /** 无人机类型 */
    private String droneType;

    /** 制造商 */
    private String manufacturer;

    /** 状态 */
    private String status;

    /** 排序字段 */
    private String orderBy;

    /** 排序方向 ASC/DESC */
    private String orderDirection;

    /** 分页偏移量 */
    private Integer offset;

    /** 每页记录数 */
    private Integer limit;

    // ========== Getter & Setter ==========

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getDroneType() {
        return droneType;
    }

    public void setDroneType(String droneType) {
        this.droneType = droneType;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public String getOrderDirection() {
        return orderDirection;
    }

    public void setOrderDirection(String orderDirection) {
        this.orderDirection = orderDirection;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }
}

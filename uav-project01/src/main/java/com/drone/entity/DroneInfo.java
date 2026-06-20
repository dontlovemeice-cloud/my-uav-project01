package com.drone.entity;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 无人机信息实体类
 */
public class DroneInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 无人机名称 */
    @NotBlank(message = "无人机名称不能为空")
    @Size(max = 100, message = "无人机名称长度不能超过100个字符")
    private String droneName;

    /** 无人机型号 */
    @NotBlank(message = "无人机型号不能为空")
    @Size(max = 100, message = "无人机型号长度不能超过100个字符")
    private String droneModel;

    /** 无人机类型：多旋翼/固定翼/直升机/垂直起降 */
    @NotBlank(message = "无人机类型不能为空")
    @Size(max = 50, message = "无人机类型长度不能超过50个字符")
    private String droneType;

    /** 最大飞行时间(分钟) */
    @Positive(message = "最大飞行时间必须大于0")
    private Double maxFlightTime;

    /** 最大航程(公里) */
    @Positive(message = "最大航程必须大于0")
    private Double maxRange;

    /** 最大飞行高度(米) */
    @Positive(message = "最大飞行高度必须大于0")
    private Double maxAltitude;

    /** 最大飞行速度(公里/小时) */
    @Positive(message = "最大飞行速度必须大于0")
    private Double maxSpeed;

    /** 最大载重(公斤) */
    @PositiveOrZero(message = "最大载重不能为负数")
    private Double maxPayload;

    /** 机身重量(公斤) */
    @Positive(message = "机身重量必须大于0")
    private Double weight;

    /** 翼展(米) */
    @Positive(message = "翼展必须大于0")
    private Double wingspan;

    /** 相机类型 */
    @Size(max = 100, message = "相机类型长度不能超过100个字符")
    private String cameraType;

    /** 相机分辨率 */
    @Size(max = 50, message = "相机分辨率长度不能超过50个字符")
    private String cameraResolution;

    /** 电池容量(mAh) */
    @Positive(message = "电池容量必须大于0")
    private Double batteryCapacity;

    /** 控制距离(公里) */
    @Positive(message = "控制距离必须大于0")
    private Double controlDistance;

    /** 是否支持GPS(0-否,1-是) */
    private Integer gpsSupport;

    /** 是否支持避障(0-否,1-是) */
    private Integer obstacleAvoidance;

    /** 防水等级 */
    @Size(max = 20, message = "防水等级长度不能超过20个字符")
    private String waterproofLevel;

    /** 制造商 */
    @Size(max = 100, message = "制造商长度不能超过100个字符")
    private String manufacturer;

    /** 生产日期 */
    private LocalDate productionDate;

    /** 参考价格(元) */
    @PositiveOrZero(message = "价格不能为负数")
    private BigDecimal price;

    /** 无人机描述 */
    private String description;

    /** 图片URL */
    private String imageUrl;

    /** 状态：ACTIVE-启用, INACTIVE-停用, MAINTENANCE-维护中 */
    @Size(max = 20, message = "状态长度不能超过20个字符")
    private String status;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;

    // ========== Getter & Setter ==========

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDroneName() {
        return droneName;
    }

    public void setDroneName(String droneName) {
        this.droneName = droneName;
    }

    public String getDroneModel() {
        return droneModel;
    }

    public void setDroneModel(String droneModel) {
        this.droneModel = droneModel;
    }

    public String getDroneType() {
        return droneType;
    }

    public void setDroneType(String droneType) {
        this.droneType = droneType;
    }

    public Double getMaxFlightTime() {
        return maxFlightTime;
    }

    public void setMaxFlightTime(Double maxFlightTime) {
        this.maxFlightTime = maxFlightTime;
    }

    public Double getMaxRange() {
        return maxRange;
    }

    public void setMaxRange(Double maxRange) {
        this.maxRange = maxRange;
    }

    public Double getMaxAltitude() {
        return maxAltitude;
    }

    public void setMaxAltitude(Double maxAltitude) {
        this.maxAltitude = maxAltitude;
    }

    public Double getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(Double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public Double getMaxPayload() {
        return maxPayload;
    }

    public void setMaxPayload(Double maxPayload) {
        this.maxPayload = maxPayload;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getWingspan() {
        return wingspan;
    }

    public void setWingspan(Double wingspan) {
        this.wingspan = wingspan;
    }

    public String getCameraType() {
        return cameraType;
    }

    public void setCameraType(String cameraType) {
        this.cameraType = cameraType;
    }

    public String getCameraResolution() {
        return cameraResolution;
    }

    public void setCameraResolution(String cameraResolution) {
        this.cameraResolution = cameraResolution;
    }

    public Double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(Double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public Double getControlDistance() {
        return controlDistance;
    }

    public void setControlDistance(Double controlDistance) {
        this.controlDistance = controlDistance;
    }

    public Integer getGpsSupport() {
        return gpsSupport;
    }

    public void setGpsSupport(Integer gpsSupport) {
        this.gpsSupport = gpsSupport;
    }

    public Integer getObstacleAvoidance() {
        return obstacleAvoidance;
    }

    public void setObstacleAvoidance(Integer obstacleAvoidance) {
        this.obstacleAvoidance = obstacleAvoidance;
    }

    public String getWaterproofLevel() {
        return waterproofLevel;
    }

    public void setWaterproofLevel(String waterproofLevel) {
        this.waterproofLevel = waterproofLevel;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(LocalDate productionDate) {
        this.productionDate = productionDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "DroneInfo{" +
                "id=" + id +
                ", droneName='" + droneName + '\'' +
                ", droneModel='" + droneModel + '\'' +
                ", droneType='" + droneType + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

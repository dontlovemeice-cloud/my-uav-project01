package com.drone.common.utils;

/**
 * 通用常量定义
 */
public final class CommonConstants {

    private CommonConstants() {
        // 工具类，禁止实例化
    }

    /** 无人机状态 - 启用 */
    public static final String STATUS_ACTIVE = "ACTIVE";

    /** 无人机状态 - 停用 */
    public static final String STATUS_INACTIVE = "INACTIVE";

    /** 无人机状态 - 维护中 */
    public static final String STATUS_MAINTENANCE = "MAINTENANCE";

    /** 无人机类型 */
    public static final String TYPE_MULTI_ROTOR = "多旋翼";
    public static final String TYPE_FIXED_WING = "固定翼";
    public static final String TYPE_HELICOPTER = "直升机";
    public static final String TYPE_VTOL = "垂直起降";

    /** 默认分页大小 */
    public static final int DEFAULT_PAGE_SIZE = 10;

    /** 最大分页大小 */
    public static final int MAX_PAGE_SIZE = 100;
}

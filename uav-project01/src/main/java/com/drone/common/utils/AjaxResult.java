package com.drone.common.utils;

import java.io.Serializable;

/**
 * Ajax响应结果封装
 */
public class AjaxResult implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 状态码 */
    private int code;

    /** 消息 */
    private String msg;

    /** 数据 */
    private Object data;

    public static AjaxResult success() {
        AjaxResult result = new AjaxResult();
        result.code = 0;
        result.msg = "操作成功";
        return result;
    }

    public static AjaxResult success(String msg) {
        AjaxResult result = new AjaxResult();
        result.code = 0;
        result.msg = msg;
        return result;
    }

    public static AjaxResult success(Object data) {
        AjaxResult result = new AjaxResult();
        result.code = 0;
        result.msg = "操作成功";
        result.data = data;
        return result;
    }

    public static AjaxResult error() {
        AjaxResult result = new AjaxResult();
        result.code = 1;
        result.msg = "操作失败";
        return result;
    }

    public static AjaxResult error(String msg) {
        AjaxResult result = new AjaxResult();
        result.code = 1;
        result.msg = msg;
        return result;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}

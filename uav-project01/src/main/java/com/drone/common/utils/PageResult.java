package com.drone.common.utils;

import java.io.Serializable;
import java.util.List;

/**
 * 分页结果封装
 */
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 当前页数据 */
    private List<T> rows;

    /** 总记录数 */
    private long total;

    /** 当前页码 */
    private int page;

    /** 每页记录数 */
    private int pageSize;

    public PageResult() {
    }

    public PageResult(List<T> rows, long total, int page, int pageSize) {
        this.rows = rows;
        this.total = total;
        this.page = page;
        this.pageSize = pageSize;
    }

    public List<T> getRows() {
        return rows;
    }

    public void setRows(List<T> rows) {
        this.rows = rows;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    /** 总页数 */
    public int getTotalPages() {
        return pageSize > 0 ? (int) Math.ceil((double) total / pageSize) : 0;
    }
}

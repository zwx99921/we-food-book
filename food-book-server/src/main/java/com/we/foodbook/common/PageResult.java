package com.we.foodbook.common;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 分页返回结果
 */

@Data
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 当前页码
     */
    private Long current;

    /**
     * 每页大小
     */
    private Long size;

    /**
     * 总页数
     */
    private Long pages;

    /**
     * 数据列表
     */
    private List<T> records;

    public PageResult() {
    }

    public PageResult(Long total, Long current, Long size, Long pages, List<T> records) {
        this.total = total;
        this.current = current;
        this.size = size;
        this.pages = pages;
        this.records = records;
    }

}

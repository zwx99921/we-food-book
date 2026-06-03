package com.we.foodbook.model.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class ThemeCollectionDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String title;

    private String content;

    private Integer status;
}

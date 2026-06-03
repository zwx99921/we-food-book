package com.we.foodbook.model.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class CarouselDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String title;

    private String description;

    private String imageUrl;

    private String linkUrl;

    private Integer sortOrder;

    private Integer status;

    private Date createTime;
}

package com.we.foodbook.model.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class ForumPostImageVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String imageUrl;
}

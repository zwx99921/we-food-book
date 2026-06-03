package com.we.foodbook.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class IngredientVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String name;

    private String imageUrl;

    private String introduction;

    private Integer calories;

    private BigDecimal protein;

    private BigDecimal fat;

    private BigDecimal carb;

    private Date createTime;
}

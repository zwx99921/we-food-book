package com.we.foodbook.model.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class IngredientDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String name;

    private String imageUrl;

    private String introduction;

    private Integer calories;

    private BigDecimal protein;

    private BigDecimal fat;

    private BigDecimal carb;

    private Integer status;
}

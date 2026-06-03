package com.we.foodbook.model.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Data
public class DailyMealDetailDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private LocalDate planDate;

    private Integer weekPlanId;

    private Integer ingredientId;

    private Integer mealType;

    private BigDecimal quantity;

    private String dishName;

    private String cookingMethod;

    private String cookingDetail;

    private Integer sortOrder;

}

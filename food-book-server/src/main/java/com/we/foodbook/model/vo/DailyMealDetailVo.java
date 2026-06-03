package com.we.foodbook.model.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Data
public class DailyMealDetailVo {

    private Integer id;

    private LocalDate planDate;

    private Integer ingredientId;

    private Integer mealType;

    private BigDecimal quantity;

    private String dishName;

    private String cookingMethod;

    private String cookingDetail;

    private Integer sortOrder;

    private Date createTime;

    // 关联食材
    private IngredientVo ingredient;

}

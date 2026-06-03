package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 每日食材明细表
 */

@Getter
@Setter
@TableName("daily_meal_detail")
public class DailyMealDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 日期
     */
    @TableField("plan_date")
    private LocalDate planDate;

    /**
     * 所属周计划ID（NULL表示独立日计划）
     */
    @TableField("week_plan_id")
    private Integer weekPlanId;

    /**
     * 食材ID
     */
    @TableField("ingredient_id")
    private Integer ingredientId;

    /**
     * 餐次 1早餐 2午餐 3晚餐 4加餐
     */
    @TableField("meal_type")
    private Integer mealType;

    /**
     * 建议用量(g/ml)
     */
    @TableField("quantity")
    private BigDecimal quantity;

    /**
     * 食谱名
     */
    @TableField("dish_name")
    private String dishName;

    /**
     * 烹饪方式
     */
    @TableField("cooking_method")
    private String cookingMethod;

    /**
     * 烹饪详情
     */
    @TableField("cooking_detail")
    private String cookingDetail;

    /**
     * 排序（同一餐次的食材显示顺序）
     */
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * 是否删除 1正常 0删除
     */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;
}

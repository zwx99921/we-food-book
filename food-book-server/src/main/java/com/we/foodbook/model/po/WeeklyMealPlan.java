package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 一周食材规划表（主表）
 */

@Getter
@Setter
@TableName("weekly_meal_plan")
public class WeeklyMealPlan implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 开始日期（周一）
     */
    @TableField("start_date")
    private LocalDate startDate;

    /**
     * 结束日期（周日）
     */
    @TableField("end_date")
    private LocalDate endDate;

    /**
     * 标题
     */
    @TableField("title")
    private String title;

    /**
     * 总体介绍/科普内容
     */
    @TableField("description")
    private String description;

    /**
     * 状态 1正常 0禁用
     */
    @TableField("status")
    private Integer status;

    /**
     * 是否删除 0正常 1删除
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

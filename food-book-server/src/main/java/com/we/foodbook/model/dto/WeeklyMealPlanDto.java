package com.we.foodbook.model.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description 周食计划 DTO
 */
@Data
public class WeeklyMealPlanDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    @NotBlank(message = "标题不能为空")
    private String title;

    @NotNull(message = "开始日期不能为空")
    private LocalDate startDate;

    @NotNull(message = "结束日期不能为空")
    private LocalDate endDate;

    private String description;

    @NotNull(message = "状态不能为空")
    private Integer status;
}

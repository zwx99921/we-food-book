package com.we.foodbook.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class WeeklyMealPlanVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private LocalDate startDate;

    private LocalDate endDate;

    private String title;

    private String description;

    private Integer status;

    private Date createTime;

}

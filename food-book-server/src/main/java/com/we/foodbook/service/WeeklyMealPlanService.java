package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.WeeklyMealPlanDto;
import com.we.foodbook.model.po.WeeklyMealPlan;
import com.we.foodbook.model.vo.WeeklyMealPlanVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 一周食材规划表（主表） 服务类
 */

public interface WeeklyMealPlanService extends IService<WeeklyMealPlan> {

    PageResult<WeeklyMealPlanVo> pageList(QueryParams queryParams);

    WeeklyMealPlanVo getById(Integer weeklyMealPlanId);

    boolean create(WeeklyMealPlanDto dto);

    boolean update(WeeklyMealPlanDto dto);

    boolean remove(Integer weeklyMealPlanId);

    List<WeeklyMealPlanVo> showList();
}

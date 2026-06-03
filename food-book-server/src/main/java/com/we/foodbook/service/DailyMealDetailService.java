package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.DailyMealDetailDto;
import com.we.foodbook.model.po.DailyMealDetail;
import com.we.foodbook.model.vo.DailyMealDetailVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 每日食材明细表 服务类
 */

public interface DailyMealDetailService extends IService<DailyMealDetail> {

    List<DailyMealDetailVo> listByWeeklyPlanId(Integer weeklyPlanId);

    DailyMealDetailVo getById(Integer id);

    boolean create(DailyMealDetailDto dailyMealDetailDto);

    boolean update(DailyMealDetailDto dailyMealDetailDto);

    boolean remove(Integer id);
}

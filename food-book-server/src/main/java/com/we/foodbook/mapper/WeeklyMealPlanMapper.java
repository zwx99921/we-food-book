package com.we.foodbook.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.we.foodbook.model.po.WeeklyMealPlan;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 一周食材规划表（主表） Mapper 接口
 */
@Mapper
public interface WeeklyMealPlanMapper extends BaseMapper<WeeklyMealPlan> {

}

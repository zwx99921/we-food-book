package com.we.foodbook.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.we.foodbook.model.po.DailyMealDetail;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 每日食材明细表 Mapper 接口
 */
@Mapper
public interface DailyMealDetailMapper extends BaseMapper<DailyMealDetail> {

}

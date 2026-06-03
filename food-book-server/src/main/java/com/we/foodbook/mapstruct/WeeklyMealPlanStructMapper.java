package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.WeeklyMealPlanDto;
import com.we.foodbook.model.po.User;
import com.we.foodbook.model.po.WeeklyMealPlan;
import com.we.foodbook.model.vo.UserVo;
import com.we.foodbook.model.vo.WeeklyMealPlanVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Mapper(componentModel = "spring")
public interface WeeklyMealPlanStructMapper {

    WeeklyMealPlanStructMapper INSTANCE = Mappers.getMapper(WeeklyMealPlanStructMapper.class);


    /**
     * DTO 转 Entity
     */
    WeeklyMealPlan dtoToEntity(WeeklyMealPlanDto dto);

    /**
     * Entity 转 VO
     */
    WeeklyMealPlanVo entityToVo(WeeklyMealPlan po);

    /**
     * Entity 转 VO List
     */
    List<WeeklyMealPlanVo> entityToVoList(List<WeeklyMealPlan> poList);

}

package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.DailyMealDetailDto;
import com.we.foodbook.model.po.DailyMealDetail;
import com.we.foodbook.model.vo.DailyMealDetailVo;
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
public interface DailyMealDetailStructMapper {

    DailyMealDetailStructMapper INSTANCE = Mappers.getMapper(DailyMealDetailStructMapper.class);

    /**
     * DTO 转 Entity
     */
    DailyMealDetail dtoToEntity(DailyMealDetailDto dto);

    /**
     * Entity 转 VO
     */
    DailyMealDetailVo entityToVo(DailyMealDetail po);

    /**
     * Entity 转 VO
     */
    List<DailyMealDetailVo> entityToVoList(List<DailyMealDetail> pos);

}

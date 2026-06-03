package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.IngredientDto;
import com.we.foodbook.model.po.Ingredient;
import com.we.foodbook.model.vo.IngredientVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description TODO
 */
@Mapper(componentModel = "spring")
public interface IngredientStructMapper {

    IngredientStructMapper INSTANCE = Mappers.getMapper(IngredientStructMapper.class);

    /**
     * DTO 转 Entity
     */
    @Mapping(target = "createTime", ignore = true)
    Ingredient dtoToEntity(IngredientDto dto);

    /**
     * Entity 转 VO
     */
    IngredientVo entityToVo(Ingredient po);

    /**
     * Entity 转 VO
     */
    List<IngredientVo> entityToVoList(List<Ingredient> pos);

}

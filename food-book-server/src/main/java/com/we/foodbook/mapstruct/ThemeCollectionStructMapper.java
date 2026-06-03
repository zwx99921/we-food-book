package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.ThemeCollectionDto;
import com.we.foodbook.model.po.ThemeCollection;
import com.we.foodbook.model.vo.ThemeCollectionVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description TODO
 */
@Mapper(componentModel = "spring")
public interface ThemeCollectionStructMapper {

    ThemeCollectionStructMapper INSTANCE = Mappers.getMapper(ThemeCollectionStructMapper.class);

    /**
     * DTO 转 Entity
     */
    ThemeCollection dtoToEntity(ThemeCollectionDto dto);

    /**
     * Entity 转 VO
     */
    ThemeCollectionVo entityToVo(ThemeCollection po);

    /**
     * Entity List 转 VO List
     */
    List<ThemeCollectionVo> entityToVoList(List<ThemeCollection> poList);

}

package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.TopicCircleDto;
import com.we.foodbook.model.po.TopicCircle;
import com.we.foodbook.model.vo.TopicCircleVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-09
 * @description TODO
 */

@Mapper(componentModel = "spring")
public interface TopicCircleStructMapper {

    TopicCircleStructMapper INSTANCE = Mappers.getMapper(TopicCircleStructMapper.class);

    /**
     * DTO 转 Entity
     */
    TopicCircle dtoToEntity(TopicCircleDto dto);

    /**
     * Entity 转 VO
     */
    TopicCircleVo entityToVo(TopicCircle po);

    /**
     * Entity List 转 VO List
     */
    List<TopicCircleVo> entityToVoList(List<TopicCircle> poList);

}

package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.FollowRelationDto;
import com.we.foodbook.model.po.FollowRelation;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@Mapper(componentModel = "spring")
public interface FollowRelationStructMapper {

    FollowRelationStructMapper INSTANCE = Mappers.getMapper(FollowRelationStructMapper.class);

    FollowRelation dtoToVo(FollowRelationDto followRelationDto);

}

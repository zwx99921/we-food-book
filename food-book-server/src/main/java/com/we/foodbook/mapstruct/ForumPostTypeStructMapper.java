package com.we.foodbook.mapstruct;

import com.we.foodbook.model.po.ForumPostType;
import com.we.foodbook.model.vo.ForumPostTypeVo;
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
public interface ForumPostTypeStructMapper {

    ForumPostTypeStructMapper INSTANCE = Mappers.getMapper(ForumPostTypeStructMapper.class);

    /**
     * Entity 转 VO
     */
    ForumPostTypeVo entityToVo(ForumPostType po);
}

package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.ForumPostDto;
import com.we.foodbook.model.po.ForumPost;
import com.we.foodbook.model.vo.ForumPostVo;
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
public interface ForumPostStructMapper {

    ForumPostStructMapper INSTANCE = Mappers.getMapper(ForumPostStructMapper.class);


    /**
     * DTO 转 Entity
     */
    ForumPost dtoToEntity(ForumPostDto dto);

    /**
     * Entity 转 VO
     */
    ForumPostVo entityToVo(ForumPost po);

    /**
     * Entity 转 VO
     */
    List<ForumPostVo> entityToVoList(List<ForumPost> poList);

}

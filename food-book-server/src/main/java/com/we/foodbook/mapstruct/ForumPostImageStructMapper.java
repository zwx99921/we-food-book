package com.we.foodbook.mapstruct;

import com.we.foodbook.model.po.ForumPostImage;
import com.we.foodbook.model.vo.ForumPostImageVo;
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
public interface ForumPostImageStructMapper {

    ForumPostImageStructMapper INSTANCE = Mappers.getMapper(ForumPostImageStructMapper.class);

    /**
     * Entity 转 VO
     */
    ForumPostImageVo entityToVo(ForumPostImage po);

    /**
     * Entity 转 VO
     */
    List<ForumPostImageVo> entityToVoList(List<ForumPostImage> pos);


}

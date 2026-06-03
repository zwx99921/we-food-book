package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.ForumCommentDto;
import com.we.foodbook.model.po.ForumComment;
import com.we.foodbook.model.vo.ForumCommentVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-15
 * @description TODO
 */

@Mapper(componentModel = "spring")
public interface ForumCommentStructMapper {

    ForumCommentStructMapper INSTANCE = Mappers.getMapper(ForumCommentStructMapper.class);

    ForumComment toPo(ForumCommentDto forumCommentDto);

    ForumCommentVo toVo(ForumComment forumComment);

    List<ForumCommentVo> toVoList(List<ForumComment> forumComments);
}

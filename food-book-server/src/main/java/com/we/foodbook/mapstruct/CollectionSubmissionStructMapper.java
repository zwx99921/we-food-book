package com.we.foodbook.mapstruct;

import com.we.foodbook.model.po.CollectionSubmission;
import com.we.foodbook.model.vo.CollectionSubmissionVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Mapper(componentModel = "spring")
public interface CollectionSubmissionStructMapper {
    CollectionSubmissionStructMapper INSTANCE = Mappers.getMapper(CollectionSubmissionStructMapper.class);

    /**
     * Entity 转 VO
     */
    CollectionSubmissionVo entityToVo(CollectionSubmission po);
}

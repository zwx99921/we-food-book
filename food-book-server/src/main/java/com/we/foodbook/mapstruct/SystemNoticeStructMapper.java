package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.SystemNoticeDto;
import com.we.foodbook.model.po.SystemNotice;
import com.we.foodbook.model.vo.SystemNoticeVo;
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
public interface SystemNoticeStructMapper {

    SystemNoticeStructMapper INSTANCE = Mappers.getMapper(SystemNoticeStructMapper.class);

    /**
     * DTO 转 Entity
     */
    @Mapping(target = "createTime", ignore = true)
    SystemNotice dtoToEntity(SystemNoticeDto dto);

    /**
     * Entity 转 VO
     */
    SystemNoticeVo entityToVo(SystemNotice po);

    /**
     * Entity 转 VO
     */
    List<SystemNoticeVo> entityToVoList(List<SystemNotice> pos);

}

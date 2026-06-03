package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.AdminDto;
import com.we.foodbook.model.po.Admin;
import com.we.foodbook.model.vo.AdminVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Mapper(componentModel = "spring")
public interface AdminStructMapper {

    AdminStructMapper INSTANCE = Mappers.getMapper(AdminStructMapper.class);

    /**
     * DTO 转 Entity
     */
    @Mapping(target = "createTime", ignore = true)
    Admin dtoToEntity(AdminDto dto);

    /**
     * Entity 转 VO
     */
    AdminVo entityToVo(Admin po);

    /**
     * Entity 转 VO
     */
    List<AdminVo> entityToVoList(List<Admin> pos);

}

package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.UserDto;
import com.we.foodbook.model.dto.UserRegisterDto;
import com.we.foodbook.model.po.User;
import com.we.foodbook.model.vo.UserVo;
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
public interface UserStructMapper {

    UserStructMapper INSTANCE = Mappers.getMapper(UserStructMapper.class);

    /**
     * DTO 转 Entity
     */
    @Mapping(target = "createTime", ignore = true)
    User dtoToEntity(UserDto dto);

    /**
     * Entity 转 VO
     */
    UserVo entityToVo(User po);

    /**
     * Entity 转 VO
     */
    List<UserVo> entityToVoList(List<User> pos);

}

package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.UserDto;
import com.we.foodbook.model.dto.UserProfileDto;
import com.we.foodbook.model.dto.UserUpdatePasswordDto;
import com.we.foodbook.model.po.User;
import com.we.foodbook.model.vo.UserVo;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 用户表 服务类
 */

public interface UserService extends IService<User> {

    PageResult<UserVo> pageList(QueryParams queryParams);

    UserVo getById(Integer userId);

    boolean save(UserDto userDto);

    boolean update(UserDto userDto);

    boolean remove(Integer userId);

    boolean register(UserDto userDto);


    boolean updateProfile(UserProfileDto userProfileDto);

    boolean updatePassword(Integer userId,UserUpdatePasswordDto userUpdatePasswordDto);
}

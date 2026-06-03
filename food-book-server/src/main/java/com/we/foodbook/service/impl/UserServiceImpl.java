package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.config.FileUploadConfig;
import com.we.foodbook.mapper.UserMapper;
import com.we.foodbook.mapstruct.UserStructMapper;
import com.we.foodbook.model.dto.UserDto;
import com.we.foodbook.model.dto.UserProfileDto;
import com.we.foodbook.model.dto.UserUpdatePasswordDto;
import com.we.foodbook.model.po.User;
import com.we.foodbook.model.vo.UserVo;
import com.we.foodbook.service.UserService;
import com.we.foodbook.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 用户表 服务实现类
 */

@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserStructMapper userStructMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private FileUploadConfig fileUploadConfig;

    @Override
    public PageResult<UserVo> pageList(QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();

        Page<User> page = new Page<>(current, size);
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(User::getUsername, keyword)
                .or()
                .like(User::getNickname, keyword)
                .or()
                .like(User::getEmail, keyword);

        Page<User> userPage = userMapper.selectPage(page, queryWrapper);
        List<UserVo> userVoList = userStructMapper.entityToVoList(userPage.getRecords());
        PageResult<UserVo> pageResult = new PageResult<>();
        pageResult.setTotal(userPage.getTotal());
        pageResult.setCurrent(userPage.getCurrent());
        pageResult.setPages(userPage.getPages());
        pageResult.setRecords(userVoList);
        return pageResult;
    }

    @Override
    public UserVo getById(Integer userId) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", userId);
        User user = userMapper.selectOne(queryWrapper);
        if (user != null) {
            return userStructMapper.entityToVo(user);
        }
        return null;
    }

    @Override
    public boolean save(UserDto userDto) {
        User user = userStructMapper.dtoToEntity(userDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean update(UserDto userDto) {
        User user = userStructMapper.dtoToEntity(userDto);
        return userMapper.updateById(user) > 0;
    }

    @Override
    public boolean remove(Integer userId) {
        return userMapper.deleteById(userId) > 0;
    }

    @Override
    public boolean register(UserDto userDto) {
        // 判断用户名或邮箱是否已存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .eq("username", userDto.getUsername())
                .or()
                .eq("email", userDto.getEmail());

        User user = userMapper.selectOne(queryWrapper);
        if (user != null) {
            log.warn("用户已存在");
            return false;
        }
        user = userStructMapper.dtoToEntity(userDto);
        if (StringUtils.hasText(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean updateProfile(UserProfileDto userProfileDto) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getId, userProfileDto.getId());
        User user = userMapper.selectOne(queryWrapper);
        if (user != null) {
            user.setNickname(userProfileDto.getNickname());
            user.setSignature(userProfileDto.getSignature());
            user.setBirthday(userProfileDto.getBirthday());
            user.setGender(userProfileDto.getGender());
            user.setHeight(userProfileDto.getHeight());
            user.setWeight(userProfileDto.getWeight());
            if (userProfileDto.getAvatarFile() != null && !userProfileDto.getAvatarFile().isEmpty()) {
                String url = FileUtils.uploadFile(userProfileDto.getAvatarFile(), fileUploadConfig.getAvatarUser());
                user.setAvatarUrl(url);
            }
            return userMapper.updateById(user) > 0;
        }
        return false;
    }

    @Override
    public boolean updatePassword(Integer userId, UserUpdatePasswordDto userUpdatePasswordDto) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getId, userId);
        User user = userMapper.selectOne(queryWrapper);
        if (user != null) {
            if (passwordEncoder.matches(userUpdatePasswordDto.getOldPassword(), user.getPassword())
                    && userUpdatePasswordDto.getNewPassword().equals(userUpdatePasswordDto.getConfirmPassword()
            )) {
                user.setPassword(passwordEncoder.encode(userUpdatePasswordDto.getNewPassword()));
                return userMapper.updateById(user) > 0;
            }
        }
        return false;
    }
}

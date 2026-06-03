package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.AdminMapper;
import com.we.foodbook.mapstruct.AdminStructMapper;
import com.we.foodbook.model.dto.AdminDto;
import com.we.foodbook.model.po.Admin;
import com.we.foodbook.model.vo.AdminVo;
import com.we.foodbook.service.AdminService;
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
 * @description 管理员表 服务实现类
 */
@Slf4j
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private AdminStructMapper adminStructMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public AdminVo getInfo(Integer adminId) {
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", adminId);
        Admin admin = adminMapper.selectOne(queryWrapper);
        return adminStructMapper.entityToVo(admin);
    }

    @Override
    public PageResult<AdminVo> pageList(QueryParams queryParams) {

        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();

        Page<Admin> page = new Page<>(current,size);

        LambdaQueryWrapper<Admin> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            queryWrapper
                    .like(Admin::getUsername, keyword)
                    .or()
                    .like(Admin::getNickname, keyword);
        }
        Page<Admin> adminPage = adminMapper.selectPage(page, queryWrapper);

        List<AdminVo> adminVoList = adminStructMapper.entityToVoList(adminPage.getRecords());

        PageResult<AdminVo> pageResult = new PageResult<>();
        pageResult.setTotal(adminPage.getTotal());
        pageResult.setCurrent(adminPage.getCurrent());
        pageResult.setSize(adminPage.getSize());
        pageResult.setPages(adminPage.getPages());
        pageResult.setRecords(adminVoList);
        return pageResult;
    }

    @Override
    public AdminVo getById(Integer adminId) {
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", adminId);
        Admin admin = adminMapper.selectOne(queryWrapper);
        if (admin != null) {
            return adminStructMapper.entityToVo(admin);
        }
        return null;
    }

    @Override
    public boolean save(AdminDto adminDto) {

        Admin admin = adminStructMapper.dtoToEntity(adminDto);

        if (StringUtils.hasText(admin.getPassword())) {
            admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        }

        return adminMapper.insert(admin) > 0;
    }

    @Override
    public boolean update(AdminDto adminDto) {

        Admin admin = adminStructMapper.dtoToEntity(adminDto);
        return adminMapper.updateById(admin) > 0;
    }

    @Override
    public boolean remove(Integer adminId) {

        return adminMapper.deleteById(adminId) > 0;
    }

    @Override
    public boolean updateProfile(AdminDto adminDto) {
        Admin existingAdmin = adminMapper.selectById(adminDto.getId());
        if (existingAdmin == null) {
            return false;
        }

        existingAdmin.setNickname(adminDto.getNickname());
        if (adminDto.getAvatarUrl() != null && !adminDto.getAvatarUrl().isEmpty()) {
            existingAdmin.setAvatarUrl(adminDto.getAvatarUrl());
        }

        return adminMapper.updateById(existingAdmin) > 0;
    }

    @Override
    public boolean changePassword(Integer adminId, String username, String oldPassword, String newPassword) {
        Admin admin = adminMapper.selectById(adminId);
        if (admin == null) {
            throw new RuntimeException("用户不存在");
        }

        if (!passwordEncoder.matches(oldPassword, admin.getPassword())) {
            throw new RuntimeException("原密码错误");
        }

        admin.setPassword(passwordEncoder.encode(newPassword));

        return adminMapper.updateById(admin) > 0;
    }
}

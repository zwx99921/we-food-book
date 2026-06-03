package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.AdminDto;
import com.we.foodbook.model.po.Admin;
import com.we.foodbook.model.vo.AdminVo;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 管理员表 服务类
 */

public interface AdminService extends IService<Admin> {

    AdminVo getInfo(Integer adminId);

    PageResult<AdminVo> pageList(QueryParams queryParams);

    AdminVo getById(Integer adminId);

    boolean save(AdminDto adminDto);

    boolean update(AdminDto adminDto);

    boolean remove(Integer adminId);

    boolean updateProfile(AdminDto adminDto);

    boolean changePassword(Integer adminId, String username, String oldPassword, String newPassword);}

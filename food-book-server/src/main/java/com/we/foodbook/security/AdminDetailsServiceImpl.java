package com.we.foodbook.security;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.we.foodbook.mapper.AdminMapper;
import com.we.foodbook.model.po.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Service("adminDetailsService")
public class AdminDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username);
        Admin admin = adminMapper.selectOne(queryWrapper);

        if (admin == null) {
            throw new UsernameNotFoundException("管理员不存在");
        }
        if (admin.getStatus() == 0) {
            throw new UsernameNotFoundException("管理员被禁用");
        }
        return new AdminDetailsImpl(admin);
    }
}

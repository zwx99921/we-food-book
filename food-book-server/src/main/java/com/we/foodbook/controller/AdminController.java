package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.AdminDto;
import com.we.foodbook.model.vo.AdminVo;
import com.we.foodbook.security.AdminDetailsImpl;
import com.we.foodbook.service.AdminService;
import com.we.foodbook.utils.JwtUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 管理员表 前端控制器
 */

@Api(tags = "管理员管理")
@Slf4j
@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private UserDetailsService adminDetailsService;

    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 登录
     */
    @ApiOperation("登录")
    @PostMapping("/login")
    public R login(@RequestBody Map<String, String> loginRequest) {
        try {
            String username = loginRequest.get("username");
            String password = loginRequest.get("password");

//            // 1. 认证用户
//            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
//            // 2. 设置认证上下文
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//            // 3. 获取用户信息
//            AdminDetailsImpl adminDetails = (AdminDetailsImpl) authentication.getPrincipal();

            AdminDetailsImpl adminDetails = (AdminDetailsImpl) adminDetailsService.loadUserByUsername(username);

            // 4. 生成 token
            String token = jwtUtils.generateToken(
                    adminDetails.getId(),
                    adminDetails.getUsername(),
                    adminDetails.getNickname(),
                    adminDetails.getAvatarUrl(),
                    "admin"
            );



            return R.ok().message("管理员登录成功").data("token", token);
        } catch (Exception e) {
            log.error("管理员登录失败: {}", e.getMessage());
            return R.error().message("管理员登录失败");
        }
    }

    /**
     * 获取当前登录信息
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("获取当前登录信息")
    @GetMapping("/info")
    public R info() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return R.error().message("未登录");
            }
            Object principal = authentication.getPrincipal();
            if (principal instanceof AdminDetailsImpl) {
                AdminDetailsImpl adminDetails = (AdminDetailsImpl) principal;
                AdminVo adminVo = new AdminVo(adminDetails.getId(), adminDetails.getUsername(), adminDetails.getNickname(), adminDetails.getAvatarUrl(), adminDetails.getStatus(), adminDetails.getCreateTime());
                return R.ok().data("admin", adminVo);
            } else if (principal instanceof Integer) {
                Integer adminId = (Integer) principal;
                AdminVo adminVo = adminService.getInfo(adminId);
                return R.ok().data("admin", adminVo);
            } else {
                return R.error().message("获取当前登录信息失败");
            }
        } catch (Exception e) {
            log.error("获取当前登录信息失败: {}", e.getMessage());
            return R.error().message("获取当前登录信息失败");
        }
    }

    /**
     * 登出
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("登出")
    @PostMapping("/logout")
    public R logout() {
        return R.ok().message("登出成功");
    }

    /**
     * 获取列表
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("获取列表")
    @GetMapping("/list")
    public R list(@Valid QueryParams queryParams) {
        try {
            PageResult<AdminVo> pageResult = adminService.pageList(queryParams);
            return R.ok().data("list",pageResult);
        } catch (Exception e) {
            log.error("获取列表失败: {}", e.getMessage());
            return R.error().message("获取列表失败");
        }
    }

    /**
     * 根据ID查询
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("根据ID查询")
    @GetMapping("/{id}")
    public R getById(@PathVariable Integer id) {
        try {
            AdminVo adminVo = adminService.getById(id);
            return R.ok().data("admin", adminVo);
        } catch (Exception e) {
            log.error("根据ID查询失败: {}", e.getMessage());
            return R.error().message("根据ID查询失败");
        }
    }

    /**
     * 添加
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("添加")
    @PostMapping
    public R create(@RequestBody @Valid AdminDto adminDto) {
        try {
            return adminService.save(adminDto) ? R.ok().message("添加成功") : R.error().message("添加失败");
        } catch (Exception e) {
            log.error("添加失败: {}", e.getMessage());
            return R.error().message("添加失败");
        }
    }

    /**
     * 修改
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("修改")
    @PutMapping
    public R update(@RequestBody @Valid AdminDto adminDto) {
        try {
            return adminService.update(adminDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    /**
     * 删除
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("删除")
    @DeleteMapping("/{id}")
    public R remove(@PathVariable Integer id) {
        try {
            return adminService.remove(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败: {}", e.getMessage());
            return R.error().message("删除失败");
        }
    }

    /**
     * 修改个人信息
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("修改个人信息")
    @PutMapping("/profile")
    public R updateProfile(@RequestBody @Valid AdminDto adminDto) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return R.error().message("未登录");
            }

            Object principal = authentication.getPrincipal();
            Integer currentUserId = null;

            if (principal instanceof AdminDetailsImpl) {
                currentUserId = ((AdminDetailsImpl) principal).getId();
            }

            if (currentUserId == null) {
                return R.error().message("获取用户信息失败");
            }

            adminDto.setId(currentUserId);
            return adminService.updateProfile(adminDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改个人信息失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    /**
     * 修改密码
     */
    @PreAuthorize("hasRole('ADMIN')")
    @ApiOperation("修改密码")
    @PutMapping("/password")
    public R changePassword(@RequestBody Map<String, String> passwordRequest) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return R.error().message("未登录");
            }

            Object principal = authentication.getPrincipal();
            Integer currentUserId = null;
            String currentUsername = null;

            if (principal instanceof AdminDetailsImpl) {
                AdminDetailsImpl adminDetails = (AdminDetailsImpl) principal;
                currentUserId = adminDetails.getId();
                currentUsername = adminDetails.getUsername();
            }

            if (currentUserId == null || currentUsername == null) {
                return R.error().message("获取用户信息失败");
            }

            String oldPassword = passwordRequest.get("oldPassword");
            String newPassword = passwordRequest.get("newPassword");

            return adminService.changePassword(currentUserId, currentUsername, oldPassword, newPassword)
                    ? R.ok().message("密码修改成功")
                    : R.error().message("密码修改失败");
        } catch (Exception e) {
            log.error("修改密码失败: {}", e.getMessage());
            return R.error().message(e.getMessage());
        }
    }


}

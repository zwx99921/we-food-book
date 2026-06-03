package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.*;
import com.we.foodbook.model.vo.UserVo;
import com.we.foodbook.security.AdminDetailsImpl;
import com.we.foodbook.security.UserDetailImpl;
import com.we.foodbook.service.UserService;
import com.we.foodbook.utils.JwtUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.Map;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 用户表 前端控制器
 */

@Api(tags = "用户管理")
@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @ApiOperation("登录")
    @PostMapping("/login")
    public R login(HttpServletRequest request, @RequestBody @Valid UserLoginDto userLoginDto) {
        try {
            // 1. 验证验证码
            HttpSession session = request.getSession();
            String savedCaptcha = (String) session.getAttribute(userLoginDto.getCaptchaId());

            if (savedCaptcha == null) {
                return R.error().message("验证码已过期，请重新获取");
            }

            // 验证后立即删除，防止重复使用
            session.removeAttribute(userLoginDto.getCaptchaId());

            if (!savedCaptcha.equalsIgnoreCase(userLoginDto.getCaptchaCode())) {
                return R.error().message("验证码错误");
            }

//             // 1. 认证用户
//            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
//            // 2. 设置认证上下文
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//            // 3. 获取用户信息
//            UserDetailImpl userDetail = (UserDetailImpl) authentication.getPrincipal();

            UserDetailImpl userDetail = (UserDetailImpl) userDetailsService.loadUserByUsername(userLoginDto.getUsername());

            if (userDetail == null) {
                return R.error().message("用户不存在");
            }

            if (!userDetail.isEnabled()) {
                return R.error().message("账号已被禁用");
            }

            if (!passwordEncoder.matches(userLoginDto.getPassword(), userDetail.getPassword())) {
                return R.error().message("用户名或密码错误");
            }

            // 4. 生成 token
            String token = jwtUtils.generateToken(
                    userDetail.getId(),
                    userDetail.getUsername(),
                    userDetail.getNickname(),
                    userDetail.getAvatarUrl(),
                    "user"
            );
            return R.ok().message("登录成功").data("token", token);
        } catch (Exception e) {
            log.error("登录失败: {}", e.getMessage());
            return R.error().message("登录失败");
        }
    }

    @ApiOperation("注册")
    @RequestMapping("/register")
    public R register(HttpServletRequest request,@RequestBody @Valid UserRegisterDto userRegisterDto) {
        try {

            String captchaId = userRegisterDto.getCaptchaId();
            String captchaCode = userRegisterDto.getCaptchaCode();

            HttpSession session = request.getSession();
            String savedCaptcha = (String) session.getAttribute(captchaId);

            if (savedCaptcha == null) {
                return R.error().message("验证码已过期，请重新获取");
            }

            session.removeAttribute(captchaId);

            if (!savedCaptcha.equalsIgnoreCase(captchaCode)) {
                return R.error().message("验证码错误");
            }

            return userService.register(userRegisterDto) ? R.ok().message("注册成功") : R.error().message("注册失败");
        } catch (Exception e) {
            log.error("注册失败: {}", e.getMessage());
            return R.error().message("注册失败");
        }
    }

    @ApiOperation("获取用户信息")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/info")
    public R info() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return R.error().message("未登录");
            }
            Object principal = authentication.getPrincipal();
            if (principal instanceof UserDetailImpl) {
                UserDetailImpl userDetail = (UserDetailImpl) principal;
                UserVo userVo = userService.getById(userDetail.getId());
                return R.ok().data("user", userVo);
            } else {
                return R.error().message("获取当前登录信息失败");
            }
        }catch (Exception e) {
            log.error("获取用户信息失败: {}", e.getMessage());
            return R.error().message("获取用户信息失败");
        }
    }

    @ApiOperation("用户登出")
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/logout")
    public R logout() {
        try {
            SecurityContextHolder.clearContext();
            return R.ok().message("登出成功");
        } catch (Exception e) {
            log.error("用户登出失败: {}", e.getMessage());
            return R.error().message("用户登出失败");
        }
    }

    @ApiOperation("修改用户信息")
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/updateInfo")
    public R updateProfile(@ModelAttribute @Valid UserProfileDto userProfileDto) {
        try {
            return userService.updateProfile(userProfileDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    @ApiOperation("修改密码")
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/updatePassword/{userId}")
    public R updatePassword(@PathVariable("userId") @Valid Integer userId, @RequestBody @Valid UserUpdatePasswordDto userUpdatePasswordDto) {
        try {
            return userService.updatePassword(userId,userUpdatePasswordDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    /**
     * 获取列表
     */
    @ApiOperation("获取列表")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/list")
    public R list(@Valid QueryParams queryParams) {
        try {
            PageResult<UserVo> pageResult = userService.pageList(queryParams);
            return R.ok().data("list", pageResult);
        } catch (Exception e) {
            log.error("获取列表失败: {}", e.getMessage());
            return R.error().message("获取列表失败");
        }
    }

    /**
     * 根据id查询
     */
    @ApiOperation("根据id查询")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public R getById(@PathVariable Integer id) {
        try {
            UserVo userVo = userService.getById(id);
            return R.ok().data("user", userVo);
        } catch (Exception e) {
            log.error("根据ID查询失败: {}", e.getMessage());
            return R.error().message("根据ID查询失败");
        }
    }

    /**
     * 添加
     */
    @ApiOperation("添加")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public R add(@RequestBody @Valid UserDto userDto) {
        try {
            return userService.save(userDto) ? R.ok().message("添加成功") : R.error().message("添加失败");
        } catch (Exception e) {
            log.error("添加失败: {}", e.getMessage());
            return R.error().message("添加失败");
        }
    }

    /**
     * 修改
     */
    @ApiOperation("修改")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping
    public R update(@RequestBody @Valid UserDto userDto) {
        try {
            return userService.update(userDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    /**
     * 删除
     */
    @ApiOperation("删除")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        try {
            return userService.remove(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败: {}", e.getMessage());
            return R.error().message("删除失败");
        }
    }

}

package com.we.foodbook.security;

import com.we.foodbook.config.JwtConfig;
import com.we.foodbook.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserDetailsService adminDetailsService;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtConfig jwtConfig;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String contentType = request.getContentType();
//        if (contentType != null && contentType.startsWith("multipart/form-data")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
        String token = getTokenFromRequest(request);
        // 没有token，直接放行（后续由SecurityConfig判断是否需要认证）
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. 验证token
        if (!jwtUtils.checkToken(token)) {
            filterChain.doFilter(request, response);
            return;
        }

        String username = jwtUtils.getUsernameFromToken(token);
        String userType = jwtUtils.getUserTypeFromToken(token);
        // token解析失败或已存在认证
        if (username == null || userType == null) {
            filterChain.doFilter(request, response);
            return;
        }

        // 已有认证信息，避免重复设置
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            UserDetails userDetails = null;
            if ( "admin".equals(userType)) {
                userDetails = adminDetailsService.loadUserByUsername(username);
            }
            if ( "user".equals(userType)) {
                userDetails = userDetailsService.loadUserByUsername(username);
            }
            if (userDetails != null) {
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        } catch (UsernameNotFoundException e) {
            // 用户不存在，不清除上下文，直接放行让后续处理
            logger.warn("用户认证失败: " + e.getMessage());
        }

        filterChain.doFilter(request, response);
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        // 1. 优先从 Authorization 头获取
        String bearerToken = request.getHeader(jwtConfig.getHeader());
        if (bearerToken != null && bearerToken.startsWith(jwtConfig.getTokenPrefix())) {
            return bearerToken.substring(7);
        }

        // 2. 兼容 X-Token 头
        String xToken = request.getHeader("X-Token");
        if (xToken != null && !xToken.trim().isEmpty()) {
            return xToken;
        }

        // 3. 可选：从参数中获取 token（适用于 WebSocket 或特殊场景）
        String paramToken = request.getParameter("token");
        if (paramToken != null && !paramToken.trim().isEmpty()) {
            return paramToken;
        }
        return null;
    }
}

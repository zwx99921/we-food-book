package com.we.foodbook.utils;

import com.we.foodbook.config.JwtConfig;
import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description Jwt 工具类
 */

@Component
public class JwtUtils {

    @Autowired
    private JwtConfig jwtConfig;

    /**
     * 生成token
     * @param adminId 管理员ID
     * @param username 用户名
     * @param nickname 昵称
     * @param avatarUrl 头像
     * @return token
     */
    public String generateToken(Integer id,String username,String nickname,String avatarUrl,String userType) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", id);
        claims.put("nickname", nickname);
        claims.put("avatarUrl", avatarUrl);
        claims.put("username", username);
        claims.put("userType", userType);

        return jwtConfig.getTokenPrefix() + Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration() * 1000))
                .signWith(SignatureAlgorithm.HS256, jwtConfig.getSecret())
                .compact();
    }

    /**
     * 判断token是否存在与有效
     */
    public boolean checkToken(String token) {
        if(StringUtils.isEmpty(token)) {
            return false;
        }
        try {
            Jwts.parser().setSigningKey(jwtConfig.getSecret()).parseClaimsJws(token);
        } catch (ExpiredJwtException e) {
            return false;
        }
        return true;
    }

    /**
     * 根据token获取Claims信息
     * @param token token字符串
     * @return Claims对象
     */
    public Claims getClaimsFromToken(String token) {
        if(StringUtils.isEmpty(token)) {
            return null;
        }
        try {
            Jws<Claims> claimsJws = Jwts.parser()
                    .setSigningKey(jwtConfig.getSecret())
                    .parseClaimsJws(token);
            return claimsJws.getBody();
        } catch (ExpiredJwtException e) {
            return e.getClaims();
        }
    }

    /**
     * 根据token获取管理员ID
     * @param token token字符串
     * @return 管理员ID
     */
    public Integer getIdFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        if (claims != null) {
            return claims.get("id", Integer.class);
        }
        return null;
    }

    /**
     * 根据token获取用户名
     * @param token token字符串
     * @return 用户名
     */
    public String getUsernameFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        if (claims != null) {
            return claims.get("username", String.class);
        }
        return null;
    }

    /**
     * 根据token获取昵称
     * @param token token字符串
     * @return 昵称
     */
    public String getNicknameFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        if (claims != null) {
            return claims.get("nickname", String.class);
        }
        return null;
    }

    /**
     * 根据token获取头像URL
     * @param token token字符串
     * @return 头像URL
     */
    public String getAvatarUrlFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        if (claims != null) {
            return claims.get("avatarUrl", String.class);
        }
        return null;
    }


    public String getUserTypeFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        if (claims != null) {
            return claims.get("userType",String.class);
        }
        return null;
    }

    /**
     * 判断token是否过期
     * @param token token字符串
     * @return 是否过期
     */
    public boolean isTokenExpired(String token) {
        Claims claims = getClaimsFromToken(token);
        if (claims != null) {
            Date expiration = claims.getExpiration();
            return expiration.before(new Date());
        }
        return true;
    }
}

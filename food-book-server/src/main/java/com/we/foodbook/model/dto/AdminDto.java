package com.we.foodbook.model.dto;

import lombok.Data;

import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class AdminDto {

    private Integer id;

    private String username;

    private String password;

    private String nickname;

    private String avatarUrl;

    private Integer status;

    private Date createTime;

}

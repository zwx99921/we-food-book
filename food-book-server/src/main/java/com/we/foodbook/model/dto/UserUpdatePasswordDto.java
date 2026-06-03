package com.we.foodbook.model.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-18
 * @description TODO
 */
@Data
public class UserUpdatePasswordDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String oldPassword;

    private String newPassword;

    private String confirmPassword;
}

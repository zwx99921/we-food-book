package com.we.foodbook.model.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-12
 * @description TODO
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class UserRegisterDto extends UserDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "验证码ID不能为空")
    private String captchaId;

    @NotBlank(message = "验证码不能为空")
    @Size(min = 4, max = 4, message = "验证码为4位字符")
    private String captchaCode;

}

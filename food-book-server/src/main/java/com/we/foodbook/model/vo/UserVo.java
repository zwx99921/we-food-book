package com.we.foodbook.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class UserVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String username;

    private String nickname;

    private String avatarUrl;

    private Integer gender;

    private LocalDate birthday;

    private BigDecimal weight;

    private BigDecimal height;

    private String email;

    private String signature;

    private Integer status;

    private Date createTime;

    private Date updateTime;
}

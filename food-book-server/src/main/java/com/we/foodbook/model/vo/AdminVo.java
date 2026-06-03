package com.we.foodbook.model.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
@NoArgsConstructor
public class AdminVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String username;

    private String nickname;

    private String avatarUrl;

    private Integer status;

    private Date createTime;

    public AdminVo(Integer id, String username, String nickname, String avatarUrl, Integer status, Date createTime) {
        this.id = id;
        this.username = username;
        this.nickname = nickname;
        this.avatarUrl = avatarUrl;
        this.status = status;
        this.createTime = createTime;
    }

}

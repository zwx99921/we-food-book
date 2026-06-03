package com.we.foodbook.model.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-09
 * @description TODO
 */

@Data
public class TopicCircleVo {

    private Integer id;

    private Integer userId;

    private String name;

    private String description;

    private Integer status;

    private Date createTime;

    // 创建者用户信息
    private UserVo user;

    // 帖子数
    private Long postCount;

    // 成员数
    private Long memberCount;
}

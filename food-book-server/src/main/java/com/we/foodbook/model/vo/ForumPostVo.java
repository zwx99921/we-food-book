package com.we.foodbook.model.vo;

import lombok.Data;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class ForumPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer userId;

    private String title;

    private String content;

    private Integer status;

    private Date createTime;

    // 帖子发起用户
    private UserVo user;

    // 帖子图片
    private List<ForumPostImageVo> images = new ArrayList<>();

    // 帖子类型
    private List<ForumPostTypeVo> types = new ArrayList<>();

}

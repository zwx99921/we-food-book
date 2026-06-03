package com.we.foodbook.model.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Data
public class CollectionSubmissionVo {

    private Integer id;

    private Integer userId;

    private Integer collectionId;

    private Integer postId;

    private Integer status;

    private Date createTime;

    // 帖子信息
    private ForumPostVo forumPost;

}

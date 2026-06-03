package com.we.foodbook.model.vo;

import com.we.foodbook.model.po.ForumPost;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-13
 * @description TODO
 */
@Data
public class TopicCircleDetailVo  implements Serializable {

    private static final long serialVersionUID = 1L;

    // 圈子信息
    private TopicCircleVo topicCircle;

    // 帖子列表
    private List<ForumPostVo> forumPostList = new ArrayList<>();

    // 成员列表
    private List<UserVo> userList = new ArrayList<>();

}

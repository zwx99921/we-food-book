package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.model.po.ForumPostType;
import com.we.foodbook.model.po.ForumPostTypeRel;
import com.we.foodbook.model.vo.ForumPostTypeVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 帖子类型关联表 服务类
 */

public interface ForumPostTypeRelService extends IService<ForumPostTypeRel> {

    List<ForumPostTypeRel> getByPostId(Integer postId);

    List<ForumPostTypeRel> getByTypeId(Integer typeId);
}

package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.model.po.ForumPostImage;
import com.we.foodbook.model.vo.ForumPostImageVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛帖子图片表 服务类
 */

public interface ForumPostImageService extends IService<ForumPostImage> {

    List<ForumPostImageVo> getListByPostId(Integer postId);

    ForumPostImageVo getByPostId(Integer id);
}

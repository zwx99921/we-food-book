package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.model.po.ForumPostType;
import com.we.foodbook.model.vo.ForumPostTypeVo;


/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 帖子类型字典表 服务类
 */

public interface ForumPostTypeService extends IService<ForumPostType> {

    ForumPostTypeVo getById(Integer id);
}

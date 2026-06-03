package com.we.foodbook.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.we.foodbook.model.po.ForumCollect;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description 帖子收藏 Mapper接口
 */
@Mapper
public interface ForumCollectMapper extends BaseMapper<ForumCollect> {
}

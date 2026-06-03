package com.we.foodbook.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.we.foodbook.model.po.FollowRelation;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description 关注/粉丝 Mapper接口
 */
@Mapper
public interface FollowRelationMapper  extends BaseMapper<FollowRelation> {
}

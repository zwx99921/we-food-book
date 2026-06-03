package com.we.foodbook.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.we.foodbook.model.po.ForumPostTypeRel;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 帖子类型关联表 Mapper 接口
 */
@Mapper
public interface ForumPostTypeRelMapper extends BaseMapper<ForumPostTypeRel> {

}

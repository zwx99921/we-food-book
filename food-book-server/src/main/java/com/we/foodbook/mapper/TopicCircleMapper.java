package com.we.foodbook.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.we.foodbook.model.po.TopicCircle;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.type.JdbcType;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 话题圈表 Mapper 接口
 */
@Mapper
public interface TopicCircleMapper extends BaseMapper<TopicCircle> {

    // 热门圈子
    @Select(
            "SELECT " +
            "   tc.id as circle_id, " +
            "   tc.user_id as user_id, " +
            "   tc.name as circle_name, " +
            "   tc.description, " +
            "   tc.create_time as create_time, " +
            "   COALESCE(pc.post_count, 0) as post_count, " +
            "   COALESCE(uc.user_count, 0) as user_count, " +
            "   (COALESCE(pc.post_count, 0) + COALESCE(uc.user_count, 0)) as total_score " +
            "FROM topic_circle tc " +
            "LEFT JOIN ( " +
            "   SELECT circle_id, COUNT(*) as post_count " +
            "   FROM topic_circle_post " +
            "   WHERE is_deleted = 0 " +
            "   GROUP BY circle_id " +
            ") pc ON tc.id = pc.circle_id " +
            "LEFT JOIN ( " +
            "   SELECT circle_id, COUNT(*) as user_count " +
            "   FROM topic_circle_user " +
            "   WHERE is_deleted = 0 " +
            "   GROUP BY circle_id " +
            ") uc ON tc.id = uc.circle_id " +
            "WHERE tc.status = 1 " +
            "AND tc.is_deleted = 0 " +
            "AND COALESCE(pc.post_count, 0) >= #{minPostCount} " +
            "AND COALESCE(uc.user_count, 0) >= #{minUserCount} " +
            "ORDER BY total_score DESC " +
            "LIMIT #{limit}"
    )
    @Results(id = "hotListResultMap", value = {
            @Result(column = "circle_id", property = "circle_id", jdbcType = JdbcType.INTEGER),
            @Result(column = "user_id", property = "user_id", jdbcType = JdbcType.INTEGER),
            @Result(column = "circle_name", property = "circle_name", jdbcType = JdbcType.VARCHAR),
            @Result(column = "description", property = "description", jdbcType = JdbcType.VARCHAR),
            @Result(column = "create_time", property = "create_time", javaType = Date.class, jdbcType = JdbcType.DATE),
            @Result(column = "post_count", property = "post_count", jdbcType = JdbcType.INTEGER),
            @Result(column = "user_count", property = "user_count", jdbcType = JdbcType.INTEGER),
            @Result(column = "total_score", property = "total_score", jdbcType = JdbcType.INTEGER),
    })
    List<Map<String, Object>> hotList(@Param("minPostCount") int minPostCount, @Param("minUserCount") int minUserCount, @Param("limit") int limit);

}

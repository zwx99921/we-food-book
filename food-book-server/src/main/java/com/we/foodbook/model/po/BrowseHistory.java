package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@TableName("browse_history")
@Getter
@Setter
public class BrowseHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 帖子id
     */
    @TableField("post_id")
    private Integer postId;

    /**
     * 浏览日期
     */
    @TableField("browse_date")
    private LocalDate browseDate;

    /**
     * 是否删除 0正常 1禁用
     */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;


}

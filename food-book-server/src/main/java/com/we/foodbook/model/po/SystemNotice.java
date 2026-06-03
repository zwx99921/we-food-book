package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 系统公告表
 */

@Getter
@Setter
@TableName("system_notice")
public class SystemNotice implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 系统公告信息标题
     */
    @TableField("title")
    private String title;

    /**
     * 系统公告信息内容
     */
    @TableField("content")
    private String content;

    /**
     * 状态 1正常 0禁用
     */
    @TableField("status")
    private Integer status;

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

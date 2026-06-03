package com.we.foodbook.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@Data
public class TopicCircleUserVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private UserVo user;

    private Date createTime;

    private Boolean isCreator;

}

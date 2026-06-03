package com.we.foodbook.model.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description TODO
 */

@Data
public class ForumPostDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer userId;

    private String title;

    private String content;

    private List<Integer> typeIds;

    private Integer themeCollectionId;

    private Integer topicCircleId;


    private List<MultipartFile> images;

}

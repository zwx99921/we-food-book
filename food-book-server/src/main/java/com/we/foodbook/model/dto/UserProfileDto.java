package com.we.foodbook.model.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */
@Data
public class UserProfileDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String nickname;

    private String signature;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    private Integer gender;

    private BigDecimal height;

    private BigDecimal weight;

    private MultipartFile avatarFile;

}

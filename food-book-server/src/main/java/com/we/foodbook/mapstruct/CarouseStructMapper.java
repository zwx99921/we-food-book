package com.we.foodbook.mapstruct;

import com.we.foodbook.model.dto.CarouselDto;
import com.we.foodbook.model.po.Carousel;
import com.we.foodbook.model.vo.CarouselVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description TODO
 */
@Mapper(componentModel = "spring")
public interface CarouseStructMapper {

    CarouseStructMapper INSTANCE = Mappers.getMapper(CarouseStructMapper.class);

    /**
     * DTO 转 Entity
     */
    @Mapping(target = "createTime", ignore = true)
    Carousel dtoToEntity(CarouselDto dto);

    /**
     * Entity 转 VO
     */
    CarouselVo entityToVo(Carousel po);

    /**
     * Entity 转 VO
     */
    List<CarouselVo> entityToVoList(List<Carousel> pos);

}

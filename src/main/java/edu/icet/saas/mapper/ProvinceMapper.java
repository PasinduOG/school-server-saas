package edu.icet.saas.mapper;

import edu.icet.saas.dto.ProvinceDto;
import edu.icet.saas.entity.ProvinceEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProvinceMapper {
    ProvinceDto toDto(ProvinceEntity provinceEntity);
    ProvinceEntity toEntity(ProvinceDto provinceDto);
}

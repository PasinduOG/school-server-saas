package edu.icet.saas.mapper;

import edu.icet.saas.dto.SchoolDto;
import edu.icet.saas.entity.SchoolEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SchoolMapper {
    SchoolDto toDto(SchoolEntity schoolEntity);
    SchoolEntity toEntity(SchoolDto schoolDto);
}

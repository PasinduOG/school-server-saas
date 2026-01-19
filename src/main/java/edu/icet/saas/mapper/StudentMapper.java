package edu.icet.saas.mapper;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.entity.StudentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentDto toDto(StudentEntity studentEntity);
    StudentEntity toEntity(StudentDto studentDto);
}

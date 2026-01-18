package edu.icet.saas.service;

import edu.icet.saas.dto.SchoolDto;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SchoolService {
    void addSchool(SchoolDto schoolDto);

    boolean updateSchool(SchoolDto schoolDto, int id);

    boolean deleteSchool(int id);

    SchoolDto getSchool(int id);

    Page<@NotNull SchoolDto> getAllSchools(Pageable pageable);
}

package edu.icet.saas.service;

import edu.icet.saas.dto.ProvinceDto;
import edu.icet.saas.exception.ProvinceNotFoundException;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ProvinceService {
    ProvinceDto getById(UUID uuid) throws ProvinceNotFoundException;
    Page<@NotNull ProvinceDto> getAll(Pageable pageable);
    void add(ProvinceDto provinceDto);
    void update(ProvinceDto provinceDto, UUID uuid) throws ProvinceNotFoundException;
    void delete(UUID uuid) throws ProvinceNotFoundException;
}

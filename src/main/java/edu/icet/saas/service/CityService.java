package edu.icet.saas.service;

import edu.icet.saas.dto.CityDto;
import edu.icet.saas.exception.CityNotFoundException;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface CityService {
    CityDto getById(UUID uuid) throws CityNotFoundException;
    Page<@NotNull CityDto> getAll();
    void add(CityDto cityDto);
    void update(CityDto cityDto, UUID uuid) throws CityNotFoundException;
    void delete(UUID uuid) throws CityNotFoundException;
}

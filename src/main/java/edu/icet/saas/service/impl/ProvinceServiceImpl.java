package edu.icet.saas.service.impl;

import edu.icet.saas.dto.ProvinceDto;
import edu.icet.saas.exception.ProvinceNotFoundException;
import edu.icet.saas.mapper.ProvinceMapper;
import edu.icet.saas.repository.ProvinceRepository;
import edu.icet.saas.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProvinceServiceImpl implements ProvinceService {
    private final ProvinceRepository repository;
    private final ProvinceMapper provinceMapper;

    @Override
    public ProvinceDto getById(UUID uuid) throws ProvinceNotFoundException {
        return provinceMapper.toDto(repository.findById(uuid)
                .orElseThrow(() -> new ProvinceNotFoundException("Province not found")));
    }

    @Override
    public Page<@NotNull ProvinceDto> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(provinceMapper::toDto);
    }

    @Override
    public void add(ProvinceDto provinceDto) {
        repository.save(provinceMapper.toEntity(provinceDto));
    }

    @Override
    public void update(ProvinceDto provinceDto, UUID uuid) {
        if (!repository.existsById(uuid)) throw new ProvinceNotFoundException("Province not found");
        provinceDto.setUuid(uuid);
        repository.save(provinceMapper.toEntity(provinceDto));
    }

    @Override
    public void delete(UUID uuid) throws ProvinceNotFoundException {
        if (!repository.existsById(uuid)) throw new ProvinceNotFoundException("Province not found");
        repository.deleteById(uuid);
    }
}

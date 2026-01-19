package edu.icet.saas.controller;

import edu.icet.saas.dto.ProvinceDto;
import edu.icet.saas.service.ProvinceService;
import edu.icet.saas.util.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/provinces")
@Tag(name = "Province Controller", description = "To manage provinces")
@RequiredArgsConstructor
public class ProvinceController {
    private final ProvinceService service;

    @GetMapping
    ResponseEntity<@NotNull ApiResponse<Page<@NotNull ProvinceDto>>> getAllProvinces(Pageable pageable) {
        Page<@NotNull ProvinceDto> provinceDtoPage = service.getAll(pageable);
        String message = "Fetched provinces: " + provinceDtoPage.getTotalElements();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, provinceDtoPage));
    }

    @GetMapping("/{uuid}")
    ResponseEntity<@NotNull ApiResponse<ProvinceDto>> getProvince(@PathVariable("uuid") UUID uuid) {
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Province found", service.getById(uuid)));
    }
}

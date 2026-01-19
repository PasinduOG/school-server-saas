package edu.icet.saas.controller;

import edu.icet.saas.dto.SchoolDto;
import edu.icet.saas.service.SchoolService;
import edu.icet.saas.util.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schools")
@Tag(name = "School Controller", description = "To manage schools")
@RequiredArgsConstructor
public class SchoolController {
    private final SchoolService service;

    @GetMapping("/{id}")
    ResponseEntity<@NotNull ApiResponse<SchoolDto>> getSchool(@PathVariable("id") int id) {
        return ResponseEntity.ok(ApiResponse.success("School found", service.getById(id)));
    }

    @GetMapping
    ResponseEntity<@NotNull ApiResponse<Page<@NotNull SchoolDto>>> getAllSchools(Pageable pageable) {
        Page<@NotNull SchoolDto> schoolDtoPage = service.getAll(pageable);
        String message = "Fetched schools: " + schoolDtoPage.getTotalElements();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, schoolDtoPage));
    }

    @PostMapping
    ResponseEntity<@NotNull ApiResponse<SchoolDto>> addSchool(@Valid @RequestBody SchoolDto schoolDto) {
        service.add(schoolDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("created", schoolDto));
    }

    @PutMapping("/{id}")
    ResponseEntity<@NotNull ApiResponse<SchoolDto>> updateSchool(@PathVariable("id") int id, @Valid @RequestBody SchoolDto schoolDto) {
        service.update(schoolDto, id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("updated", schoolDto));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<@NotNull ApiResponse<SchoolDto>> deleteSchool(@PathVariable("id") int id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("deleted", null));
    }
}

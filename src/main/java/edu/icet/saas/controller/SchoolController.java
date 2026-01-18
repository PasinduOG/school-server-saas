package edu.icet.saas.controller;

import edu.icet.saas.dto.SchoolDto;
import edu.icet.saas.service.SchoolService;
import edu.icet.saas.util.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

    @GetMapping("/get/{id}")
    ResponseEntity<@NotNull ApiResponse<SchoolDto>> getSchool(@PathVariable("id") int id) {
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("School found", service.getSchool(id)));
    }

    @GetMapping("/get-all")
    ResponseEntity<@NotNull ApiResponse<Page<@NotNull SchoolDto>>> getAllSchools(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<@NotNull SchoolDto> schoolDtoPage = service.getAllSchools(pageable);
        String message = "Fetched schools: " + schoolDtoPage.getTotalElements();
        return ResponseEntity.ok(ApiResponse.success(message, schoolDtoPage));
    }

    @PostMapping("/add")
    ResponseEntity<@NotNull ApiResponse<SchoolDto>> addSchool(@RequestBody SchoolDto schoolDto) {
        service.addSchool(schoolDto);
        return ResponseEntity.ok(ApiResponse.success("created", schoolDto));
    }

    @PutMapping("/update/{id}")
    ResponseEntity<@NotNull ApiResponse<?>> updateSchool(@PathVariable("id") int id, @RequestBody SchoolDto schoolDto) {
        boolean isUpdated = service.updateSchool(schoolDto, id);
        if (!isUpdated) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error("Student not found"));
        return ResponseEntity.ok(ApiResponse.success("updated", schoolDto));
    }
}

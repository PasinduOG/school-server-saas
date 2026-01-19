package edu.icet.saas.controller;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.service.StudentService;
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
@RequestMapping("/students")
@Tag(name = "Student Controller", description = "To manage students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @GetMapping("/get/{id}")
    ResponseEntity<@NotNull ApiResponse<StudentDto>> getStudent(@PathVariable("id") UUID uuid) {
        StudentDto studentDto = service.getById(uuid);
        return ResponseEntity.ok(ApiResponse.success("Student found", studentDto));
    }

    @GetMapping("/get-all")
    ResponseEntity<@NotNull ApiResponse<Page<@NotNull StudentDto>>> getAllStudents(Pageable pageable) {
        Page<@NotNull StudentDto> studentDtoPage = service.getAll(pageable);
        String message = "Fetched students: " + studentDtoPage.getTotalElements();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, studentDtoPage));
    }

    @PostMapping("/add")
    ResponseEntity<@NotNull ApiResponse<StudentDto>> addStudent(@RequestBody StudentDto studentDto) {
        service.add(studentDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("created", studentDto));
    }

    @PutMapping("/update/{id}")
    ResponseEntity<@NotNull ApiResponse<StudentDto>> updateStudent(@PathVariable("id") UUID id, @RequestBody StudentDto studentDto) {
        service.update(studentDto, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("updated", studentDto));
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<@NotNull ApiResponse<Void>> removeStudent(@PathVariable("id") UUID id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("deleted"));
    }
}

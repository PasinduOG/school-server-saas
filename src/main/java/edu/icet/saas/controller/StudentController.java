package edu.icet.saas.controller;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.service.StudentService;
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

import java.util.UUID;

@RestController
@RequestMapping("/students")
@Tag(name = "Student Controller", description = "To manage students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @GetMapping("/get/{id}")
    ResponseEntity<@NotNull ApiResponse<StudentDto>> getStudent(@PathVariable("id") UUID uuid) {
        StudentDto studentDto = service.getStudent(uuid);
        if (studentDto == null) ResponseEntity.ok(ApiResponse.status("No data"));
        return ResponseEntity.ok(ApiResponse.success("Student found", studentDto));
    }

    @GetMapping("/get-all")
    ResponseEntity<@NotNull ApiResponse<Page<@NotNull StudentDto>>> getAllStudents(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<@NotNull StudentDto> studentDtoPage = service.getAllStudents(pageable);
        String message = "Fetched students: " + studentDtoPage.getTotalElements();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, studentDtoPage));
    }

    @PostMapping("/add")
    ResponseEntity<@NotNull ApiResponse<StudentDto>> addStudent(@RequestBody StudentDto studentDto) {
        service.addStudent(studentDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("created", studentDto));
    }

    @PutMapping("/update/{id}")
    ResponseEntity<@NotNull ApiResponse<?>> updateStudent(@PathVariable("id") UUID id, @RequestBody StudentDto studentDto) {
        boolean isUpdated = service.updateStudent(studentDto, id);
        if (!isUpdated) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error("Student not found"));
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("update", studentDto));
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<@NotNull ApiResponse<Void>> removeStudent(@PathVariable("id") UUID id) {
        boolean isDeleted = service.deleteStudent(id);
        if (!isDeleted) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error("User not found"));
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.status("deleted"));
    }
}

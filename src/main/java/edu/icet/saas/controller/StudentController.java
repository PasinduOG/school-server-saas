package edu.icet.saas.controller;

import edu.icet.saas.dto.StudentDto;
import edu.icet.saas.service.StudentService;
import edu.icet.saas.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @GetMapping("/get/{id}")
    ResponseEntity<ApiResponse<StudentDto>> getStudent(@PathVariable("id") UUID uuid){
        StudentDto studentDto = service.getStudent(uuid);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiResponse<>("User found", studentDto)
        );
    }

    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<StudentDto>>> getAllStudents(){
        List<StudentDto> studentDtoList = service.getAllStudents();
        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiResponse<>(studentDtoList.size() <= 1 ? studentDtoList.size() + " found!" : " students found!", studentDtoList)
        );
    }

    @PostMapping("/add")
    ResponseEntity<ApiResponse<StudentDto>> addStudent(@RequestBody StudentDto studentDto){
        service.addStudent(studentDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>("success", studentDto)
        );
    }

    @PutMapping("/update/{id}")
    ResponseEntity<ApiResponse<StudentDto>> updateStudent(@PathVariable("id") UUID id, @RequestBody StudentDto studentDto){
        service.updateStudent(studentDto, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>("updated", studentDto)
        );
    }

    @DeleteMapping("/delete/{id}")
    @PutMapping("/update/{id}")
    ResponseEntity<ApiResponse<StudentDto>> removeStudent(@PathVariable("id") UUID id){
        service.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>("Removed")
        );
    }
}

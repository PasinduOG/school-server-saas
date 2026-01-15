package edu.icet.saas.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"id", "schoolId", "name", "classRoom", "age", "phone", "address"})
public class StudentDto {
    private UUID id;
    private Integer schoolId;
    private String name;
    private String classRoom;
    private Integer age;
    private String phone;
    private String address;
}

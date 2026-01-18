package edu.icet.saas.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"id", "name", "address", "cityId", "provinceId"})
public class SchoolDto {
    private Integer id;
    private String name;
    private String address;
    private String cityId;
    private String provinceId;
}

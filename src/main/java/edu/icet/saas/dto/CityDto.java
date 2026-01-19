package edu.icet.saas.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"uuid", "name", "provinceId"})
public class CityDto {
    private UUID uuid;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotNull(message = "UUID cannot be empty")
    private UUID provinceId;
}

package edu.icet.saas.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonPropertyOrder({"status", "data", "timestamp"})
public class ApiResponse<T> {
    private String status;
    private T data;
    private LocalDateTime timestamp;

    public ApiResponse(String status, T data) {
        this.status = status;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(message, data);
    }

    public static ApiResponse<Void> error(String message) {
        return new ApiResponse<>(message, null);
    }

    public static ApiResponse<Void> status(String status) {
        return new ApiResponse<>(status, null);
    }
}

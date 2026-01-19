package edu.icet.saas.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonPropertyOrder({"status", "data", "timestamp"})
public class ApiResponse<T> {
    private final String status;
    private final T data;
    private final LocalDateTime timestamp;

    private ApiResponse(String status, T data) {
        this.status = status;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public static ApiResponse<Void> success(String message) {
        return new ApiResponse<>(message, null);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(message, data);
    }

    public static ApiResponse<Void> status(String status) {
        return new ApiResponse<>(status, null);
    }

    public static <T> ApiResponse<T> status(String message, T data){
        return new ApiResponse<>(message, data);
    }
}

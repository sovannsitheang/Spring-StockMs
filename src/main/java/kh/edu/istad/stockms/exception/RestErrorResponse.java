package kh.edu.istad.stockms.exception;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record RestErrorResponse<T>(
        Integer status,
        String message,
        LocalDateTime timestamp,
        T details
) {
}

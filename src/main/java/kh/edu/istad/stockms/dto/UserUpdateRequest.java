package kh.edu.istad.stockms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
        @NotBlank
        @Size(min = 2, max = 40)
        String name,

        @NotNull
        Boolean isActive
) {
}

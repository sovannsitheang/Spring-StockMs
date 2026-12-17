package kh.edu.istad.stockms.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryUpdateIconRequest(@NotBlank String icon) {
}
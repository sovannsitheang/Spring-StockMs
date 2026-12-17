package kh.edu.istad.restapi.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryUpdateIconRequest(@NotBlank String icon) {
}
package com.petsalud.backendpetsalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
        @NotBlank @Email @Schema(example = "ana.perez@example.com") String email,
        @NotBlank @Size(min = 8, max = 72) @Schema(example = "ClaveSegura123!", format = "password") String password,
        @NotBlank @Schema(example = "Ana") String nombre,
        @NotBlank @Schema(example = "Pérez") String apellido,
        @Schema(example = "+56912345678") String telefono,
        @Schema(example = "Calle 123, Santiago") String direccion) {
}

package com.challenge.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicoRequest(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotBlank String autorNombre,
        @NotBlank String cursoNombre
) {}

package com.example.foro.alura.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record DatosRegistroTopico(
        @NotBlank
        String titulo,
        @NotBlank
        String mensaje,
        @NotBlank
        String autor,   // Agregamos este
        @NotBlank
        String curso    // Y este
) {
}
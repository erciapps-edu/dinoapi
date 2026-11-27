package es.pimda.dinosaurios.dinosaurio.dto;

import jakarta.validation.constraints.*;

public record DinosaurioRequestDto(
    @NotBlank String nombre,
    @NotBlank String especie,
    @NotNull @PositiveOrZero Double peso
) { }

package br.com.fiap3esa.orbitalwatch.domain.leitura;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosRegistroLeitura(
        @NotNull
        Long sensorId,

        @NotNull
        Double valor,

        @NotBlank
        String unidade) {
}

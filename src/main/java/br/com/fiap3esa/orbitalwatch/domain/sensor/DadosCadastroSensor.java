package br.com.fiap3esa.orbitalwatch.domain.sensor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroSensor(
        @NotBlank
        String nome,

        @NotNull
        TipoSensor tipo,

        @NotNull
        Double limiteMinimo,

        @NotNull
        Double limiteMaximo,

        @NotBlank
        String unidade,

        Long sateliteId) {
}

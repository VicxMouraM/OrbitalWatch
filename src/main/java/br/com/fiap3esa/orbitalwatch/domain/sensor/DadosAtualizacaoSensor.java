package br.com.fiap3esa.orbitalwatch.domain.sensor;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoSensor(
        @NotNull
        Long id,
        String nome,
        Double limiteMinimo,
        Double limiteMaximo) {
}

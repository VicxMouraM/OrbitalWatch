package br.com.fiap3esa.orbitalwatch.domain.satelite;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record DadosCadastroSatelite(
        @NotBlank
        String nome,

        @NotBlank
        String noradId,

        @NotNull
        @Positive
        Double altitudeOrbitalKm,

        @NotNull
        Double inclinacaoGraus,

        @NotNull
        TipoSatelite tipo,

        @NotNull
        LocalDateTime dataLancamento) {
}

package br.com.fiap3esa.orbitalwatch.domain.satelite;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoSatelite(
        @NotNull
        Long id,
        String nome,
        Double altitudeOrbitalKm,
        Double inclinacaoGraus,
        TipoSatelite tipo,
        StatusSatelite status) {
}

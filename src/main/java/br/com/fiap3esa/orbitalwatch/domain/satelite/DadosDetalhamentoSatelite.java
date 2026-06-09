package br.com.fiap3esa.orbitalwatch.domain.satelite;

import java.time.LocalDateTime;

public record DadosDetalhamentoSatelite(
        Long id,
        String nome,
        String noradId,
        Double altitudeOrbitalKm,
        Double inclinacaoGraus,
        TipoSatelite tipo,
        StatusSatelite status,
        LocalDateTime dataLancamento,
        boolean ativo) {

    public DadosDetalhamentoSatelite(Satelite satelite) {
        this(
                satelite.getId(),
                satelite.getNome(),
                satelite.getNoradId(),
                satelite.getAltitudeOrbitalKm(),
                satelite.getInclinacaoGraus(),
                satelite.getTipo(),
                satelite.getStatus(),
                satelite.getDataLancamento(),
                satelite.isAtivo()
        );
    }
}

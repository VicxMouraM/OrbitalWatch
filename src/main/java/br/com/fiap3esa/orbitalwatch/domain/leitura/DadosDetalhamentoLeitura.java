package br.com.fiap3esa.orbitalwatch.domain.leitura;

import java.time.LocalDateTime;

public record DadosDetalhamentoLeitura(
        Long id,
        Long sensorId,
        Double valor,
        String unidade,
        LocalDateTime registradaEm,
        Boolean anomalia,
        String observacao) {

    public DadosDetalhamentoLeitura(Leitura leitura) {
        this(
                leitura.getId(),
                leitura.getSensorId(),
                leitura.getValor(),
                leitura.getUnidade(),
                leitura.getRegistradaEm(),
                leitura.getAnomalia(),
                leitura.getObservacao()
        );
    }
}

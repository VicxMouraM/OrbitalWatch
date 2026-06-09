package br.com.fiap3esa.orbitalwatch.domain.alerta;

import java.time.LocalDateTime;

public record DadosDetalhamentoAlerta(
        Long id,
        Long sensorId,
        Long leituraId,
        String mensagem,
        NivelAlerta nivel,
        LocalDateTime geradoEm,
        boolean resolvido,
        LocalDateTime resolvidoEm) {

    public DadosDetalhamentoAlerta(Alerta alerta) {
        this(
                alerta.getId(),
                alerta.getSensorId(),
                alerta.getLeituraId(),
                alerta.getMensagem(),
                alerta.getNivel(),
                alerta.getGeradoEm(),
                alerta.isResolvido(),
                alerta.getResolvidoEm()
        );
    }
}

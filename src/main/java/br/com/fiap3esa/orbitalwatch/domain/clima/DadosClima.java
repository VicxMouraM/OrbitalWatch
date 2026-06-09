package br.com.fiap3esa.orbitalwatch.domain.clima;

import java.time.LocalDateTime;

public record DadosClima(
        String cidade,
        String pais,
        Double temperaturaC,
        Double umidadePct,
        Double velocidadeVentoMs,
        String descricao,
        LocalDateTime consultadoEm) {
}

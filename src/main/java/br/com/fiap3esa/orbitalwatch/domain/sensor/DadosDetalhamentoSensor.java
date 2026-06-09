package br.com.fiap3esa.orbitalwatch.domain.sensor;

public record DadosDetalhamentoSensor(
        Long id,
        String nome,
        TipoSensor tipo,
        Double limiteMinimo,
        Double limiteMaximo,
        String unidade,
        Long sateliteId,
        boolean ativo) {

    public DadosDetalhamentoSensor(Sensor sensor) {
        this(
                sensor.getId(),
                sensor.getNome(),
                sensor.getTipo(),
                sensor.getLimiteMinimo(),
                sensor.getLimiteMaximo(),
                sensor.getUnidade(),
                sensor.getSateliteId(),
                sensor.isAtivo()
        );
    }
}

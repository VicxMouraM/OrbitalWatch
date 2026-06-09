package br.com.fiap3esa.orbitalwatch.domain.sensor;

public record DadosListagemSensor(
        Long id,
        String nome,
        TipoSensor tipo,
        String unidade,
        Long sateliteId) {

    public DadosListagemSensor(Sensor sensor) {
        this(
                sensor.getId(),
                sensor.getNome(),
                sensor.getTipo(),
                sensor.getUnidade(),
                sensor.getSateliteId()
        );
    }
}

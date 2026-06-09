package br.com.fiap3esa.orbitalwatch.service;

import br.com.fiap3esa.orbitalwatch.domain.alerta.Alerta;
import br.com.fiap3esa.orbitalwatch.domain.alerta.AlertaRepository;
import br.com.fiap3esa.orbitalwatch.domain.alerta.NivelAlerta;
import br.com.fiap3esa.orbitalwatch.domain.leitura.*;
import br.com.fiap3esa.orbitalwatch.domain.sensor.Sensor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LeituraService {

    private final LeituraRepository leituraRepository;
    private final AlertaRepository alertaRepository;
    private final SensorService sensorService;

    public LeituraService(LeituraRepository leituraRepository,
                          AlertaRepository alertaRepository,
                          SensorService sensorService) {
        this.leituraRepository = leituraRepository;
        this.alertaRepository = alertaRepository;
        this.sensorService = sensorService;
    }

    @Transactional
    public DadosDetalhamentoLeitura registrarLeitura(DadosRegistroLeitura dados) {
        Sensor sensor = sensorService.buscarSensorEntidade(dados.sensorId());

        boolean isAnomalia = sensor.isValorAnomalico(dados.valor());
        var leitura = new Leitura(dados, isAnomalia);
        var salva = leituraRepository.save(leitura);

        if (isAnomalia) {
            NivelAlerta nivel = classificarNivel(dados.valor(), sensor);
            var alerta = new Alerta(
                    sensor.getId(),
                    salva.getId(),
                    String.format("Sensor '%s' registrou valor %.2f %s — fora do intervalo [%.2f, %.2f]",
                            sensor.getNome(), dados.valor(), dados.unidade(),
                            sensor.getLimiteMinimo(), sensor.getLimiteMaximo()),
                    nivel
            );
            alertaRepository.save(alerta);
        }

        return new DadosDetalhamentoLeitura(salva);
    }

    public Page<DadosDetalhamentoLeitura> listarPorSensor(Long sensorId, Pageable paginacao) {
        return leituraRepository.findAllBySensorId(sensorId, paginacao)
                .map(DadosDetalhamentoLeitura::new);
    }

    public List<DadosDetalhamentoLeitura> listarAnomalias() {
        return leituraRepository.findAllByAnomaliaTrue()
                .stream()
                .map(DadosDetalhamentoLeitura::new)
                .toList();
    }

    public List<DadosDetalhamentoLeitura> listarPorPeriodo(Long sensorId,
                                                            LocalDateTime inicio,
                                                            LocalDateTime fim) {
        return leituraRepository
                .findAllBySensorIdAndRegistradaEmBetween(sensorId, inicio, fim)
                .stream()
                .map(DadosDetalhamentoLeitura::new)
                .toList();
    }

    private NivelAlerta classificarNivel(Double valor, Sensor sensor) {
        double range = sensor.getLimiteMaximo() - sensor.getLimiteMinimo();
        double desvio = Math.abs(valor - sensor.getLimiteMaximo()) / range;

        if (desvio > 1.0) return NivelAlerta.EMERGENCIA;
        if (desvio > 0.5) return NivelAlerta.CRITICO;
        if (desvio > 0.2) return NivelAlerta.AVISO;
        return NivelAlerta.INFO;
    }
}

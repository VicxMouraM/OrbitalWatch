package br.com.fiap3esa.orbitalwatch.service;

import br.com.fiap3esa.orbitalwatch.domain.sensor.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SensorService {

    private final SensorRepository repository;

    public SensorService(SensorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public DadosDetalhamentoSensor cadastrarSensor(DadosCadastroSensor dados) {
        var sensor = new Sensor(dados);
        var saved = repository.save(sensor);
        return new DadosDetalhamentoSensor(saved);
    }

    public Page<DadosListagemSensor> listarSensores(Pageable paginacao) {
        return repository.findAllByAtivoTrue(paginacao)
                .map(DadosListagemSensor::new);
    }

    public DadosDetalhamentoSensor detalharSensor(Long id) {
        var sensor = repository.findById(id)
                .orElseThrow(() -> new SensorNotFoundException("Sensor com ID " + id + " não encontrado!"));
        return new DadosDetalhamentoSensor(sensor);
    }

    public List<DadosListagemSensor> listarPorSatelite(Long sateliteId) {
        return repository.findAllBySateliteId(sateliteId)
                .stream()
                .map(DadosListagemSensor::new)
                .toList();
    }

    @Transactional
    public DadosDetalhamentoSensor atualizarSensor(DadosAtualizacaoSensor dados) {
        var sensor = repository.findById(dados.id())
                .orElseThrow(() -> new SensorNotFoundException("Sensor com ID " + dados.id() + " não encontrado!"));
        sensor.atualizarInformacoes(dados);
        var saved = repository.save(sensor);
        return new DadosDetalhamentoSensor(saved);
    }

    @Transactional
    public void desativarSensor(Long id) {
        var sensor = repository.findById(id)
                .orElseThrow(() -> new SensorNotFoundException("Sensor com ID " + id + " não encontrado!"));
        sensor.desativar();
        repository.save(sensor);
    }

    public Sensor buscarSensorEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new SensorNotFoundException("Sensor com ID " + id + " não encontrado!"));
    }
}

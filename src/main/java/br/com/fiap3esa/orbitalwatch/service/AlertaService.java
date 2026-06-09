package br.com.fiap3esa.orbitalwatch.service;

import br.com.fiap3esa.orbitalwatch.domain.alerta.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlertaService {

    private final AlertaRepository repository;

    public AlertaService(AlertaRepository repository) {
        this.repository = repository;
    }

    public Page<DadosDetalhamentoAlerta> listarAbertos(Pageable paginacao) {
        return repository.findAllByResolvidoFalse(paginacao)
                .map(DadosDetalhamentoAlerta::new);
    }

    public Page<DadosDetalhamentoAlerta> listarPorNivel(NivelAlerta nivel, Pageable paginacao) {
        return repository.findAllByNivel(nivel, paginacao)
                .map(DadosDetalhamentoAlerta::new);
    }

    public DadosDetalhamentoAlerta detalharAlerta(Long id) {
        var alerta = repository.findById(id)
                .orElseThrow(() -> new AlertaNotFoundException("Alerta com ID " + id + " não encontrado!"));
        return new DadosDetalhamentoAlerta(alerta);
    }

    @Transactional
    public DadosDetalhamentoAlerta resolverAlerta(Long id) {
        var alerta = repository.findById(id)
                .orElseThrow(() -> new AlertaNotFoundException("Alerta com ID " + id + " não encontrado!"));
        alerta.resolver();
        var saved = repository.save(alerta);
        return new DadosDetalhamentoAlerta(saved);
    }
}

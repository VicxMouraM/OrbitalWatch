package br.com.fiap3esa.orbitalwatch.service;

import br.com.fiap3esa.orbitalwatch.domain.satelite.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SateliteService {

    private final SateliteRepository repository;

    public SateliteService(SateliteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public DadosDetalhamentoSatelite cadastrarSatelite(DadosCadastroSatelite dados) {
        var satelite = new Satelite(dados);
        var saved = repository.save(satelite);
        return new DadosDetalhamentoSatelite(saved);
    }

    public Page<DadosListagemSatelite> listarSatelites(Pageable paginacao) {
        return repository.findAllByAtivoTrue(paginacao)
                .map(DadosListagemSatelite::new);
    }

    public DadosDetalhamentoSatelite detalharSatelite(Long id) {
        var satelite = repository.findById(id)
                .orElseThrow(() -> new SateliteNotFoundException("Satélite com ID " + id + " não encontrado!"));
        return new DadosDetalhamentoSatelite(satelite);
    }

    @Transactional
    public DadosDetalhamentoSatelite atualizarSatelite(DadosAtualizacaoSatelite dados) {
        var satelite = repository.findById(dados.id())
                .orElseThrow(() -> new SateliteNotFoundException("Satélite com ID " + dados.id() + " não encontrado!"));
        satelite.atualizarInformacoes(dados);
        var saved = repository.save(satelite);
        return new DadosDetalhamentoSatelite(saved);
    }

    @Transactional
    public void desativarSatelite(Long id) {
        var satelite = repository.findById(id)
                .orElseThrow(() -> new SateliteNotFoundException("Satélite com ID " + id + " não encontrado!"));
        satelite.desativar();
        repository.save(satelite);
    }
}

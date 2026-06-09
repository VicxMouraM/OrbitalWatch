package br.com.fiap3esa.orbitalwatch.controller;

import br.com.fiap3esa.orbitalwatch.domain.satelite.*;
import br.com.fiap3esa.orbitalwatch.service.SateliteService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/satelites")
public class SateliteController {

    private final SateliteService service;

    public SateliteController(SateliteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DadosDetalhamentoSatelite> cadastrarSatelite(
            @RequestBody @Valid DadosCadastroSatelite dados,
            UriComponentsBuilder uriBuilder) {
        DadosDetalhamentoSatelite dto = service.cadastrarSatelite(dados);
        URI uri = uriBuilder.path("/satelites/{id}").buildAndExpand(dto.id()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemSatelite>> listarSatelites(
            @PageableDefault(size = 10, sort = "nome") Pageable paginacao) {
        return ResponseEntity.ok(service.listarSatelites(paginacao));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoSatelite> detalharSatelite(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalharSatelite(id));
    }

    @PutMapping
    public ResponseEntity<DadosDetalhamentoSatelite> atualizarSatelite(
            @RequestBody @Valid DadosAtualizacaoSatelite dados) {
        return ResponseEntity.ok(service.atualizarSatelite(dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desativarSatelite(@PathVariable Long id) {
        service.desativarSatelite(id);
        return ResponseEntity.noContent().build();
    }
}

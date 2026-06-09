package br.com.fiap3esa.orbitalwatch.controller;

import br.com.fiap3esa.orbitalwatch.domain.sensor.*;
import br.com.fiap3esa.orbitalwatch.service.SensorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/sensores")
public class SensorController {

    private final SensorService service;

    public SensorController(SensorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DadosDetalhamentoSensor> cadastrarSensor(
            @RequestBody @Valid DadosCadastroSensor dados,
            UriComponentsBuilder uriBuilder) {
        DadosDetalhamentoSensor dto = service.cadastrarSensor(dados);
        URI uri = uriBuilder.path("/sensores/{id}").buildAndExpand(dto.id()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemSensor>> listarSensores(
            @PageableDefault(size = 10, sort = "nome") Pageable paginacao) {
        return ResponseEntity.ok(service.listarSensores(paginacao));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoSensor> detalharSensor(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalharSensor(id));
    }

    @GetMapping("/satelite/{sateliteId}")
    public ResponseEntity<List<DadosListagemSensor>> listarPorSatelite(@PathVariable Long sateliteId) {
        return ResponseEntity.ok(service.listarPorSatelite(sateliteId));
    }

    @PutMapping
    public ResponseEntity<DadosDetalhamentoSensor> atualizarSensor(
            @RequestBody @Valid DadosAtualizacaoSensor dados) {
        return ResponseEntity.ok(service.atualizarSensor(dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desativarSensor(@PathVariable Long id) {
        service.desativarSensor(id);
        return ResponseEntity.noContent().build();
    }
}

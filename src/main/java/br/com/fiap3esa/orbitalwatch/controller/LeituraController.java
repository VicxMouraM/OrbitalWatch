package br.com.fiap3esa.orbitalwatch.controller;

import br.com.fiap3esa.orbitalwatch.domain.leitura.*;
import br.com.fiap3esa.orbitalwatch.service.LeituraService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/leituras")
public class LeituraController {

    private final LeituraService service;

    public LeituraController(LeituraService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DadosDetalhamentoLeitura> registrarLeitura(
            @RequestBody @Valid DadosRegistroLeitura dados,
            UriComponentsBuilder uriBuilder) {
        DadosDetalhamentoLeitura dto = service.registrarLeitura(dados);
        URI uri = uriBuilder.path("/leituras/{id}").buildAndExpand(dto.id()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping("/sensor/{sensorId}")
    public ResponseEntity<Page<DadosDetalhamentoLeitura>> listarPorSensor(
            @PathVariable Long sensorId,
            @PageableDefault(size = 20, sort = "registradaEm") Pageable paginacao) {
        return ResponseEntity.ok(service.listarPorSensor(sensorId, paginacao));
    }

    @GetMapping("/anomalias")
    public ResponseEntity<List<DadosDetalhamentoLeitura>> listarAnomalias() {
        return ResponseEntity.ok(service.listarAnomalias());
    }

    @GetMapping("/sensor/{sensorId}/periodo")
    public ResponseEntity<List<DadosDetalhamentoLeitura>> listarPorPeriodo(
            @PathVariable Long sensorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim) {
        return ResponseEntity.ok(service.listarPorPeriodo(sensorId, inicio, fim));
    }
}

package br.com.fiap3esa.orbitalwatch.controller;

import br.com.fiap3esa.orbitalwatch.domain.alerta.*;
import br.com.fiap3esa.orbitalwatch.service.AlertaService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alertas")
public class AlertaController {

    private final AlertaService service;

    public AlertaController(AlertaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<DadosDetalhamentoAlerta>> listarAbertos(
            @PageableDefault(size = 10, sort = "geradoEm") Pageable paginacao) {
        return ResponseEntity.ok(service.listarAbertos(paginacao));
    }

    @GetMapping("/nivel/{nivel}")
    public ResponseEntity<Page<DadosDetalhamentoAlerta>> listarPorNivel(
            @PathVariable NivelAlerta nivel,
            @PageableDefault(size = 10) Pageable paginacao) {
        return ResponseEntity.ok(service.listarPorNivel(nivel, paginacao));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoAlerta> detalharAlerta(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalharAlerta(id));
    }

    @PatchMapping("/{id}/resolver")
    public ResponseEntity<DadosDetalhamentoAlerta> resolverAlerta(@PathVariable Long id) {
        return ResponseEntity.ok(service.resolverAlerta(id));
    }
}

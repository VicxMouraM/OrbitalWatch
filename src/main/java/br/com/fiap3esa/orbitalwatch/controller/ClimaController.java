package br.com.fiap3esa.orbitalwatch.controller;

import br.com.fiap3esa.orbitalwatch.domain.clima.DadosClima;
import br.com.fiap3esa.orbitalwatch.service.ClimaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clima")
public class ClimaController {

    private final ClimaService service;

    public ClimaController(ClimaService service) {
        this.service = service;
    }

    @GetMapping("/{cidade}")
    public ResponseEntity<DadosClima> consultarClima(@PathVariable String cidade) {
        return ResponseEntity.ok(service.consultarClimaPorCidade(cidade));
    }
}

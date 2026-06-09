package br.com.fiap3esa.orbitalwatch.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health_check")
public class HealthCheckController {
    @GetMapping
    public String healthCheck() {
        return "OrbitalWatch API operacional — Sistema de Monitoramento Espacial e Ambiental | FIAP GS 2026";
    }
}

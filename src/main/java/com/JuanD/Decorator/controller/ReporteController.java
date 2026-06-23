package com.JuanD.Decorator.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.JuanD.Decorator.service.ReporteService;

@RestController
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/reporte")
    public String obtenerReporte() {
        return reporteService.generarReporte();
    }
}
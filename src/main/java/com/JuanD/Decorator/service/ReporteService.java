package com.JuanD.Decorator.service;

import org.springframework.stereotype.Service;

import com.JuanD.Decorator.decorador.ObservacionesDecorator;
import com.JuanD.Decorator.decorador.PromedioDecorator;
import com.JuanD.Decorator.decorador.Reporte;
import com.JuanD.Decorator.decorador.ReporteBasico;

@Service
public class ReporteService {

    public String generarReporte() {

        Reporte reporte = new ReporteBasico();

        reporte = new PromedioDecorator(reporte);
        reporte = new ObservacionesDecorator(reporte);

        return reporte.generar();
    }
}
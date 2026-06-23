package com.JuanD.Decorator.decorador;


import org.springframework.stereotype.Component;

@Component
public class ReporteBasico implements Reporte {

    @Override
    public String generar() {
        return "Reporte del estudiante";
    }
}
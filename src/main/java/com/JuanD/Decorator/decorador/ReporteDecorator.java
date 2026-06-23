package com.JuanD.Decorator.decorador;

public abstract class ReporteDecorator implements Reporte {

    protected Reporte reporte;

    public ReporteDecorator(Reporte reporte) {
        this.reporte = reporte;
    }

    @Override
    public String generar() {
        return reporte.generar();
    }
}

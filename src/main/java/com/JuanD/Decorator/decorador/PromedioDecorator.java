package com.JuanD.Decorator.decorador;

public class PromedioDecorator extends ReporteDecorator {

    public PromedioDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generar() {
        return super.generar() + " | Promedio: 4.5";
    }
}

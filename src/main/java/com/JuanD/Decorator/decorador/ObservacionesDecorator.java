package com.JuanD.Decorator.decorador;

public class ObservacionesDecorator extends ReporteDecorator {

    public ObservacionesDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generar() {
        return super.generar() + " | Observación: Excelente desempeño";
    }
}

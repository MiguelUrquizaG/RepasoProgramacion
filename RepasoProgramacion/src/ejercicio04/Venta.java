package ejercicio04;

import java.util.List;

public class Venta {

    private List<LineaVenta> lineas;

    public Venta(List<LineaVenta> lineas) {
        this.lineas = lineas;
    }

    public List<LineaVenta> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaVenta> lineas) {
        this.lineas = lineas;
    }
}

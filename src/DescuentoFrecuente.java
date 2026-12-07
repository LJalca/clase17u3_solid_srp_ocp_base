public class DescuentoFrecuente implements PoliticaDescuento {
    @Override
    public double calcularDescuento(double montoBase) {
        // TODO 4 (OCP): Retornar un descuento del 15% (montoBase * 0.15) sin modificar CalculadoraFactura.
        return 0.0;
    }

    @Override
    public String getNombre() {
        // TODO 4 (OCP): Retornar "Frecuente (15%)".
        return "PENDIENTE";
    }
}

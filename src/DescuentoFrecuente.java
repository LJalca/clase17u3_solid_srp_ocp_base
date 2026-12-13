public class DescuentoFrecuente implements PoliticaDescuento {

    @Override
    public double calcularDescuento(double montoBase) {
        return montoBase * 0.15;
    }

    @Override
    public String getNombre() {
        return "Frecuente (15%)";
    }
}
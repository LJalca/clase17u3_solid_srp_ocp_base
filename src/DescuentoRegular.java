public class DescuentoRegular implements PoliticaDescuento {
    @Override
    public double calcularDescuento(double montoBase) {
        return montoBase * 0.05;
    }

    @Override
    public String getNombre() {
        return "Regular (5%)";
    }
}

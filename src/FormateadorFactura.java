import java.util.Locale;

public class FormateadorFactura {

    public String formatearResumen(Factura factura, PoliticaDescuento politica, CalculadoraFactura calculadora) {
        String nombrePolitica = (politica != null) ? politica.getNombre() : "Sin descuento";
        double total = calculadora.calcularTotal(factura, politica);
        String totalFormateado = String.format(Locale.US, "%.2f", total);

        return factura.getNumero()
                + " | "
                + factura.getCliente()
                + " | Politica: "
                + nombrePolitica
                + " | Total: $"
                + totalFormateado;
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Clase de ejemplo para diagnostico TA: mezcla 4 responsabilidades en un solo lugar.
public class FacturaSobrecargada {
    private String numero;
    private String cliente;
    private double montoBase;
    private String tipoCliente;
    private List<String> registro = new ArrayList<>();

    public FacturaSobrecargada(String numero, String cliente, double montoBase, String tipoCliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.montoBase = montoBase;
        this.tipoCliente = tipoCliente;
    }

    // Responsabilidad 1 y 2 mezcladas: reglas if/else rigidas + calculo tributario
    public double calcularTotal() {
        double descuento = 0.0;
        if ("REGULAR".equals(tipoCliente)) {
            descuento = montoBase * 0.05;
        } else if ("FRECUENTE".equals(tipoCliente)) {
            descuento = montoBase * 0.15;
        }
        double subtotal = montoBase - descuento;
        return subtotal * 1.15;
    }

    // Responsabilidad 3: formateo de salida
    public String generarResumen() {
        return numero + " | " + cliente + " | Total: $" + String.format(Locale.US, "%.2f", calcularTotal());
    }

    // Responsabilidad 4: persistencia en lista interna
    public void guardarEnRegistro() {
        registro.add(generarResumen());
    }
}

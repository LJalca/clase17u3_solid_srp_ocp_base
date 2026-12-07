public class Factura {
    private String numero;
    private String cliente;
    private double montoBase;

    public Factura(String numero, String cliente, double montoBase) {
        this.numero = numero;
        this.cliente = cliente;
        this.montoBase = montoBase >= 0 ? montoBase : 0.0;
    }

    public String getNumero() { return numero; }
    public String getCliente() { return cliente; }
    public double getMontoBase() { return montoBase; }
}

public class Main {
    public static void main(String[] args) {
        CalculadoraFactura calculadora = new CalculadoraFactura();
        FormateadorFactura formateador = new FormateadorFactura();
        RepositorioFactura repositorio = new RepositorioFactura();

        Factura f1 = new Factura("FAC-001", "Comercial Manabi", 100.00);
        PoliticaDescuento reg = new DescuentoRegular();
        double total1 = calculadora.calcularTotal(f1, reg);
        repositorio.guardar(f1);
        System.out.println(formateador.formatearResumen(f1, reg, calculadora));

        Factura f2 = new Factura("FAC-002", "Agroindustria Sur", 200.00);
        PoliticaDescuento frec = new DescuentoFrecuente();
        double total2 = calculadora.calcularTotal(f2, frec);
        repositorio.guardar(f2);
        System.out.println(formateador.formatearResumen(f2, frec, calculadora));

        System.out.println("Facturas guardadas: " + repositorio.contarGuardadas());
    }
}

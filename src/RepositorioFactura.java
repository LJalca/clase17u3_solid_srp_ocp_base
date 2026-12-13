import java.util.ArrayList;
import java.util.List;

public class RepositorioFactura {
    private List<Factura> facturasGuardadas = new ArrayList<>();

    public void guardar(Factura factura) {
        if (factura != null) {
            facturasGuardadas.add(factura);
        }
    }

    public int contarGuardadas() {
        return facturasGuardadas.size();
    }
}
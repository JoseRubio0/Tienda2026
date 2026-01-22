package joserubio0.tienda2026;

public class LineaPedido {


    private String idArticulo;
    private int unidades;

    public LineaPedido(String idArticulo, int unidades) {
        this.idArticulo = idArticulo;
        this.unidades = unidades;
    }

    @Override
    public String toString() {
        return "LineaPedido{" + "idArticulo=" + idArticulo + ", unidades=" + unidades + '}';
    }
}

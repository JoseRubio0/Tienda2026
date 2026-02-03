package joserubio0.tienda2026;

public class LineaPedido {
    
    private String idArticulo;
    private int unidades;

    public String getIdArticulo() {
        return idArticulo;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setIdArticulo(String idArticulo) {
        this.idArticulo = idArticulo;
    }

    public void setUnidades(int unidades) {
        this.unidades = unidades;
    }



    public LineaPedido(String idArticulo, int unidades) {
        this.idArticulo = idArticulo;
        this.unidades = unidades;
    }

    @Override
    public String toString() {
        return idArticulo + " - " + unidades;
    }
}

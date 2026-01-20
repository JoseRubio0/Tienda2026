package joserubio0.tienda2026;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pedido {

    private String idPedido;
    private String descripcion;
    private LocalDate fechaPedido;
    private ArrayList<LineaPedido> cestaCompra;
}

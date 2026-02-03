package joserubio0.tienda2026;

/**
 *
 * @author JoseRubio0
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Tienda2026 {

    static Scanner sc = new Scanner(System.in);
    private ArrayList<Pedido> pedidos;
    private HashMap<String, Articulo> articulos;
    private HashMap<String, Cliente> clientes;

    public Tienda2026() {
        pedidos = new ArrayList();
        articulos = new HashMap();
        clientes = new HashMap();
    }

    public static void main(String[] args) {
        Tienda2026 t2026 = new Tienda2026();
        t2026.cargaDatos();
        t2026.menuPrincipal();

    }

    //<editor-fold defaultstate="collapsed" desc="MENUS">
    private void menuPrincipal() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU PRINCIPAL");
            System.out.println("\t\t\t 1.Menu Articulos");
            System.out.println("\t\t\t 2.Menu Clientes");
            System.out.println("\t\t\t 3.Menu Pedidos");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    menuArticulos();
                    break;
                case 2:
                    menuClientes();
                    break;
                case 3:
                    menuPedidos();
                    break;
            }
        } while (opcion != 9);

    }

    private void menuArticulos() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE ARTICULOS");
            System.out.println("\t\t\t 1.Alta articulo");
            System.out.println("\t\t\t 2.Baja articulo");
            System.out.println("\t\t\t 3.Reposicion articulos");
            System.out.println("\t\t\t 4.Listado de articulos");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    altaArticulos();
                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:
                    listaArticulos();
                    break;

            }
        } while (opcion != 9);

    }

    private void menuClientes() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE CLIENTES");
            System.out.println("\t\t\t 1.Alta cliente");
            System.out.println("\t\t\t 2.Baja cliente");
            System.out.println("\t\t\t 3.Modificar cliente");
            System.out.println("\t\t\t 3.Lista clientes");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:

                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;

            }
        } while (opcion != 9);

    }

    private void menuPedidos() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE PEDIDOS");
            System.out.println("\t\t\t 1.Nuevo pedido");
            System.out.println("\t\t\t 2.Modificar pedido");
            System.out.println("\t\t\t 3.Borrar pedido");
            System.out.println("\t\t\t 4.Listado de pedidos");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    nuevoPedido();
                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:
                    listadoPedidos();
                    break;

            }
        } while (opcion != 9);

    }
//</editor-fold>
    //<editor-fold defaultstate="collapsed" desc="ARTICULOS">

    public void altaArticulos() {
        String idArticulo, descripcion, existencias, pvp;

        System.out.print("ALTA DE NUEVO ARTICULO: ");
        do {
            System.out.println("IdArticulo (IDENTIFICADOR): ");
            idArticulo = sc.nextLine();
        } while (!idArticulo.matches("[1-6] [-] [0-9] [0-9]") || articulos.containsKey(idArticulo));

        System.out.print("Introduce la descripcion del producto:  ");
        descripcion = sc.nextLine();

        do {
            System.out.println("Numero de existencias: ");
            existencias = sc.nextLine();
        } while (!MetodosAux.esInt(existencias));

        do {
            System.out.println("PVP: ");
            pvp = sc.nextLine();
        } while (!MetodosAux.esDouble(pvp));

        Articulo a = new Articulo(idArticulo, descripcion, Integer.parseInt(existencias), Double.parseDouble(pvp));
        articulos.put(idArticulo, a);
        System.out.println("Articulo añadido con exito");
    }

    public void listaArticulos() {
        for (Articulo a : articulos.values()) {
            System.out.println(a);
        }

    }
//</editor-fold>
    //<editor-fold defaultstate="collapsed" desc="CLIENTES">

    public void listaClientes() {
        System.out.println("");
        for (Cliente c : clientes.values()) {
            System.out.println(c);
        }
        System.out.println("");
        for (String s : clientes.keySet()) {
            System.out.println(s);
        }
    }
//</editor-fold>
    //<editor-fold defaultstate="collapsed" desc="PEDIDOS">

    private String generaIdPedido(String idCliente) {
        String nuevoId; // variable para ir construyendo un nuevo idPedido
        // Calculamos en la variable contador cuantos pedidos tiene el cliente seleccionado
        int contador = 0;
        for (Pedido p : pedidos) {
            if (p.getClientePedido().getIdCliente().equalsIgnoreCase(idCliente)) {
                contador++;
            }
        }
        contador++; //sumamos a contador 1 para el nuevo pedido
        nuevoId = idCliente + " - " + String.format("%03d", contador) + " / " + LocalDate.now().getYear();
        return nuevoId;
    }

    private void stock(String idArticulo, int unidades) throws StockCero, StockInsuficiente {
        if (articulos.get(idArticulo).getExistencias() == 0) {
            throw new StockCero("0 unidades disponibles de: " + articulos.get(idArticulo).getDescripcion());
        }
        if (articulos.get(idArticulo).getExistencias() < unidades) {
            throw new StockInsuficiente("unidades disponibles de " + articulos.get(idArticulo).getDescripcion());
        }
    }

    private void nuevoPedido() {
        sc.nextLine();
        String idCliente;
        do {
            System.out.println("DNI (id) CLIENTE:");
            idCliente = sc.nextLine().toUpperCase();
            if (!clientes.containsKey(idCliente)) {
                System.out.println("No es cliente de la tienda."
                        + " Desea darse de alta o compra como invitado");
            }
        } while (!MetodosAux.validarDNI(idCliente));

        ArrayList<LineaPedido> cestaCompra = new ArrayList();
        String idArticulo;
        int unidades = 0;
        System.out.print("Teclee el ID del artículo deseado (FIN para terminar la compra)");
        idArticulo = sc.next();
        while (!idArticulo.equalsIgnoreCase("FIN")) {
            System.out.print("Teclea las unidades deseadas: ");
            unidades = sc.nextInt();

            try {
                stock(idArticulo, unidades);
                cestaCompra.add(new LineaPedido(idArticulo, unidades));
                //articulos.get(idArticulo).setExistencias(articulos.get(idArticulo).getExistencias()-unidades);
            } catch (StockCero ex) {
                System.out.println(ex.getMessage());
            } catch (StockInsuficiente ex) {
                System.out.println(ex.getMessage());
                System.out.println("¿Quiere hacer el pedido con las unidades existentes?");
                String respuesta = sc.next();
                if (respuesta.equalsIgnoreCase("SI")) {
                    cestaCompra.add(new LineaPedido(idArticulo, articulos.get(idArticulo).getExistencias()));
                    articulos.get(idArticulo).setExistencias(0);
                }
            }
            System.out.print("Teclee el ID del artículo deseado (FIN para terminar la compra)");
            idArticulo = sc.next();
        }
        if (!cestaCompra.isEmpty()) {
            System.out.println("Este es tu pedido");
            double totalPedido = 0;
            double totalLinea = 0;
            for (LineaPedido l : cestaCompra) {
                totalLinea = l.getUnidades() * articulos.get(l.getIdArticulo()).getPvp();
                totalPedido += totalLinea;
                System.out.println(l.getIdArticulo() + "-"
                        + articulos.get(l.getIdArticulo()).getDescripcion()
                        + " - " + l.getUnidades()
                        + " - (" + articulos.get(l.getIdArticulo()).getPvp() + ")"
                        + " - " + totalLinea);
            }
            System.out.println("Total:" + totalPedido);
            System.out.println("Procedemos con la compra (SI/NO) ");
            String respuesta = sc.next();
            if (respuesta.equalsIgnoreCase("SI")) {
                pedidos.add(new Pedido(generaIdPedido(idCliente), clientes.get(idCliente),
                        LocalDate.now(), cestaCompra));
                for (LineaPedido l : cestaCompra) {
                    articulos.get(l.getIdArticulo())
                            .setExistencias(articulos.get(l.getIdArticulo()).getExistencias() - l.getUnidades());
                }
            }
        }
    }

    private double totalPedido(Pedido p) {
        double totalPedido = 0;
        for (LineaPedido l : p.getCestaCompra()) {
            totalPedido += l.getUnidades() * articulos.get(l.getIdArticulo()).getPvp();
        }
        return totalPedido;
    }

    private void listadoPedidos() {
        System.out.println("");
        for (Pedido p : pedidos) {
            System.out.println(p + "- Total: " + totalPedido(p));
        }

        System.out.println("\n");
        pedidos.stream().sorted(Comparator.comparing(p -> totalPedido(p)))
                .forEach(p -> System.out.println(p + "- Total: " + totalPedido(p)));

        System.out.println("\n");
        pedidos.stream().sorted(Comparator.comparing(p -> totalPedido((Pedido) p)).reversed())
                .forEach(p -> System.out.println(p + "- Total: " + totalPedido(p)));
    }

    //</editor-fold>
    //<editor-fold defaultstate="collapsed" desc="CARGADATOS">
    public void cargaDatos() {
        clientes.put("80580845T", new Cliente("80580845T", "ANA ", "658111111", "ana@gmail.com"));
        clientes.put("36347775R", new Cliente("36347775R", "LOLA", "649222222", "lola@gmail.com"));
        clientes.put("63921307Y", new Cliente("63921307Y", "JUAN", "652333333", "juan@gmail.com"));
        clientes.put("02337565Y", new Cliente("02337565Y", "EDU", "634567890", "edu@gmail.com"));

        articulos.put("1-11", new Articulo("1-11", "RATON LOGITECH ST ", 14, 15));
        articulos.put("1-22", new Articulo("1-22", "TECLADO STANDARD  ", 9, 18));
        articulos.put("2-11", new Articulo("2-11", "HDD SEAGATE 1 TB  ", 16, 80));
        articulos.put("2-22", new Articulo("2-22", "SSD KINGSTOM 256GB", 9, 70));
        articulos.put("2-33", new Articulo("2-33", "SSD KINGSTOM 512GB", 0, 200));
        articulos.put("3-22", new Articulo("3-22", "EPSON PRINT XP300 ", 5, 80));
        articulos.put("4-11", new Articulo("4-11", "ASUS  MONITOR  22 ", 5, 100));
        articulos.put("4-22", new Articulo("4-22", "HP MONITOR LED 28 ", 5, 180));
        articulos.put("4-33", new Articulo("4-33", "SAMSUNG ODISSEY G5", 12, 580));

        LocalDate hoy = LocalDate.now();
        pedidos.add(new Pedido("80580845T-001/2025", clientes.get("80580845T"), hoy.minusDays(1), new ArrayList<>(List.of(new LineaPedido("1-11", 3), new LineaPedido("4-22", 3)))));
        pedidos.add(new Pedido("80580845T-002/2025", clientes.get("80580845T"), hoy.minusDays(2), new ArrayList<>(List.of(new LineaPedido("4-11", 3), new LineaPedido("4-22", 2), new LineaPedido("4-33", 4)))));
        pedidos.add(new Pedido("36347775R-001/2025", clientes.get("36347775R"), hoy.minusDays(3), new ArrayList<>(List.of(new LineaPedido("4-22", 1), new LineaPedido("2-22", 3)))));
        pedidos.add(new Pedido("36347775R-002/2025", clientes.get("36347775R"), hoy.minusDays(5), new ArrayList<>(List.of(new LineaPedido("4-33", 3), new LineaPedido("2-11", 3)))));
        pedidos.add(new Pedido("63921307Y-001/2025", clientes.get("63921307Y"), hoy.minusDays(4), new ArrayList<>(List.of(new LineaPedido("2-11", 5), new LineaPedido("2-33", 3), new LineaPedido("4-33", 2)))));
    }
    //</editor-fold>
}

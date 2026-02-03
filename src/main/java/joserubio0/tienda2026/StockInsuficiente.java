package joserubio0.tienda2026;

/**
 *
 * @author 1dawd29
 */
public class StockInsuficiente extends Exception{
    public StockInsuficiente(String cadena){
        super(cadena); //Llama al constructor de Exception y le pasa el contenido
    }
}

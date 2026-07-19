package Cliente;

import ListaProductos.ListadeProductos;
import ListaProductos.Producto;

public class Cliente {

    public static final int BASICO = 1;
    public static final int AFILIADO = 2;
    public static final int PREMIUM = 3;

    private String nombre;
    private int prioridad; // 1: básico, 2: afiliado, 3: premium
    private ListadeProductos carrito;

    public Cliente(String nombre, int prioridad) {
        if (!prioridadValida(prioridad)) {
            throw new IllegalArgumentException("La prioridad debe ser 1 (básico), 2 (afiliado) o 3 (premium).");
        }

        this.nombre = nombre;
        this.prioridad = prioridad;
        this.carrito = new ListadeProductos();
    }

    private boolean prioridadValida(int prioridad) {
        return prioridad == BASICO || prioridad == AFILIADO || prioridad == PREMIUM;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public ListadeProductos getCarrito() {
        return carrito;
    }

    public String getPrioridadTexto() {
        switch (prioridad) {
            case BASICO: return "Básico";
            case AFILIADO: return "Afiliado";
            case PREMIUM: return "Premium";
            default: return "Desconocida";
        }
    }

    // Agrega un producto (ya con la cantidad deseada por el cliente) al carrito
    public void agregarProductoAlCarrito(Producto producto) {
        carrito.insertarFinal(producto);
    }

    // Imprime la factura del cliente: sus datos y el reporte de costos de su carrito
    public void mostrarFactura() {
        System.out.println("============================");
        System.out.println("        FACTURA");
        System.out.println("============================");
        System.out.println("Cliente: " + nombre);
        System.out.println("Prioridad de atención: " + getPrioridadTexto());
        System.out.println("----------------------------");
        carrito.reporteCostos();
    }
}

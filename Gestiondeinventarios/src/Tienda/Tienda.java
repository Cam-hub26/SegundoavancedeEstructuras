package Tienda;

import ArbolProductos.ArbolProductos;
import Cliente.Cliente;
import ColaClientes.ColaClientes;
import ListaProductos.Producto;

public class Tienda {

    private ArbolProductos inventario;
    private ColaClientes colaClientes;

    public Tienda() {
        this.inventario = new ArbolProductos();
        this.colaClientes = new ColaClientes();
    }

    public ArbolProductos getInventario() {
        return inventario;
    }

    public ColaClientes getColaClientes() {
        return colaClientes;
    }

    public void agregarProductoInventario(Producto producto) {
        inventario.insertar(producto);
    }

    public void registrarCliente(Cliente cliente) {
        colaClientes.encolar(cliente);
    }

    // Atiende al siguiente cliente según prioridad y muestra su factura
    public void atenderSiguienteCliente() {
        Cliente cliente = colaClientes.atenderSiguiente();

        if (cliente == null) {
            System.out.println("No hay clientes en espera.");
            return;
        }

        cliente.mostrarFactura();
    }
}

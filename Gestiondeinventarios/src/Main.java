import java.util.Scanner;

import ArbolProductos.ArbolProductos;
import Cliente.Cliente;
import ListaProductos.Producto;
import Tienda.Tienda;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Tienda tienda = new Tienda();

    public static void menu() {

        int opcion;

        do {
            System.out.println("\n=== TIENDA DE ZAPATOS - GESTION DE VENTAS EN LINEA ===");
            System.out.println("1. Insertar producto al inventario");
            System.out.println("2. Registrar cliente en la cola (armar carrito)");
            System.out.println("3. Atender siguiente cliente (generar factura)");
            System.out.println("4. Mostrar inventario de la tienda");
            System.out.println("5. Mostrar clientes en espera");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    insertarProducto();
                    break;
                case 2:
                    registrarCliente();
                    break;
                case 3:
                    tienda.atenderSiguienteCliente();
                    break;
                case 4:
                    tienda.getInventario().mostrarInventario();
                    break;
                case 5:
                    tienda.getColaClientes().mostrarCola();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    // ---------- Opción 1: Insertar producto al inventario ----------
    private static void insertarProducto() {

        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Precio: ");
        double precio = leerDouble();

        String categoria = elegirCategoria();
        if (categoria == null) {
            System.out.println("Categoría inválida. Operación cancelada.");
            return;
        }

        System.out.print("Cantidad en stock: ");
        int cantidad = leerEntero();

        try {
            Producto nuevo = new Producto(nombre, precio, categoria, cantidad);
            tienda.agregarProductoInventario(nuevo);
            System.out.println("Producto agregado correctamente al inventario.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String elegirCategoria() {
        System.out.println("Categorías disponibles:");
        System.out.println("1. Zapatos Deportivos");
        System.out.println("2. Zapatos Formales");
        System.out.println("3. Sandalias");
        System.out.println("4. Botas");
        System.out.print("Seleccione una categoría: ");

        int opcionCategoria = leerEntero();

        switch (opcionCategoria) {
            case 1: return Producto.DEPORTIVO;
            case 2: return Producto.FORMAL;
            case 3: return Producto.SANDALIA;
            case 4: return Producto.BOTA;
            default: return null;
        }
    }

    // ---------- Opción 2: Registrar cliente y armar su carrito ----------
    private static void registrarCliente() {

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.println("Prioridad de atención:");
        System.out.println("1. Básico");
        System.out.println("2. Afiliado");
        System.out.println("3. Premium");
        System.out.print("Seleccione la prioridad: ");
        int prioridad = leerEntero();

        Cliente cliente;
        try {
            cliente = new Cliente(nombre, prioridad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        armarCarrito(cliente);

        tienda.registrarCliente(cliente);
        System.out.println("Cliente registrado correctamente en la cola de atención.");
    }

    private static void armarCarrito(Cliente cliente) {

        ArbolProductos inventario = tienda.getInventario();

        if (inventario.estaVacio()) {
            System.out.println("El inventario está vacío. El cliente quedará registrado sin productos en el carrito.");
            return;
        }

        boolean seguir = true;

        while (seguir) {
            System.out.println("\nInventario disponible:");
            inventario.mostrarInventario();

            System.out.print("Nombre del producto a agregar al carrito (0 para terminar): ");
            String nombreProducto = sc.nextLine();

            if (nombreProducto.equals("0")) {
                seguir = false;
                continue;
            }

            Producto disponible = inventario.buscar(nombreProducto);

            if (disponible == null) {
                System.out.println("Ese producto no existe en el inventario.");
                continue;
            }

            System.out.print("Cantidad deseada (disponible: " + disponible.getCantidad() + "): ");
            int cantidad = leerEntero();

            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor a cero.");
                continue;
            }

            boolean descontado = inventario.disminuirStock(disponible.getNombre(), cantidad);

            if (!descontado) {
                System.out.println("No hay suficiente stock disponible.");
                continue;
            }

            Producto itemCarrito = new Producto(disponible.getNombre(), disponible.getPrecio(),
                    disponible.getCategoria(), cantidad);
            cliente.agregarProductoAlCarrito(itemCarrito);

            System.out.println("Producto agregado al carrito.");

            System.out.print("¿Desea agregar otro producto? (s/n): ");
            String respuesta = sc.nextLine();
            seguir = respuesta.equalsIgnoreCase("s");
        }
    }

    // ---------- Utilidades de lectura ----------
    private static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    private static double leerDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }

    public static void main(String[] args) {
        menu();
    }
}

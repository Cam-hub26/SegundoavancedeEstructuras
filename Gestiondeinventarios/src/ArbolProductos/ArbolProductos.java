package ArbolProductos;

import ListaProductos.Producto;

public class ArbolProductos {

    private NodoArbol raiz;

    public ArbolProductos() {
        raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    // Insertar un producto nuevo en el árbol usando su nombre como llave
    public void insertar(Producto producto) {
        raiz = insertarRec(raiz, producto);
    }

    private NodoArbol insertarRec(NodoArbol nodo, Producto producto) {
        if (nodo == null) {
            return new NodoArbol(producto);
        }

        int comparacion = producto.getNombre().compareToIgnoreCase(nodo.getProducto().getNombre());

        if (comparacion < 0) {
            nodo.setIzquierdo(insertarRec(nodo.getIzquierdo(), producto));
        } else if (comparacion > 0) {
            nodo.setDerecho(insertarRec(nodo.getDerecho(), producto));
        } else {
            // Ya existe un producto con ese nombre: se suma la cantidad al stock existente
            nodo.getProducto().setCantidad(nodo.getProducto().getCantidad() + producto.getCantidad());
        }

        return nodo;
    }

    // Buscar un producto por nombre (llave del árbol)
    public Producto buscar(String nombre) {
        NodoArbol actual = raiz;

        while (actual != null) {
            int comparacion = nombre.compareToIgnoreCase(actual.getProducto().getNombre());

            if (comparacion == 0) {
                return actual.getProducto();
            } else if (comparacion < 0) {
                actual = actual.getIzquierdo();
            } else {
                actual = actual.getDerecho();
            }
        }
        return null;
    }

    public boolean existe(String nombre) {
        return buscar(nombre) != null;
    }

    // Descuenta stock de un producto del inventario (usado al armar el carrito de un Cliente)
    // Retorna true si había suficiente stock y se pudo descontar
    public boolean disminuirStock(String nombre, int cantidad) {
        Producto producto = buscar(nombre);

        if (producto == null || cantidad <= 0 || producto.getCantidad() < cantidad) {
            return false;
        }

        producto.setCantidad(producto.getCantidad() - cantidad);
        return true;
    }

    // Recorrido inorden: muestra los productos ordenados alfabéticamente por nombre
    public void mostrarInventario() {
        if (estaVacio()) {
            System.out.println("El inventario de la tienda está vacío.");
            return;
        }
        inOrden(raiz);
    }

    private void inOrden(NodoArbol nodo) {
        if (nodo == null) {
            return;
        }
        inOrden(nodo.getIzquierdo());
        nodo.getProducto().mostrarProducto();
        System.out.println("---------------------------");
        inOrden(nodo.getDerecho());
    }
}

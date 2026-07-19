package ColaClientes;

import Cliente.Cliente;

public class ColaClientes {

    private NodoCola frente;

    public ColaClientes() {
        frente = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    // Encola un cliente al final (orden de llegada)
    public void encolar(Cliente cliente) {
        NodoCola nuevo = new NodoCola(cliente);

        if (frente == null) {
            frente = nuevo;
            return;
        }

        NodoCola actual = frente;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        actual.setSiguiente(nuevo);
    }

    // Atiende al cliente de mayor prioridad. En caso de empate, gana el que está
    // más cerca del frente de la cola (el primero encontrado en el recorrido).
    public Cliente atenderSiguiente() {
        if (estaVacia()) {
            return null;
        }

        NodoCola mejor = frente;
        NodoCola mejorAnterior = null;

        NodoCola anterior = frente;
        NodoCola actual = frente.getSiguiente();

        while (actual != null) {
            if (actual.getCliente().getPrioridad() > mejor.getCliente().getPrioridad()) {
                mejor = actual;
                mejorAnterior = anterior;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }

        if (mejorAnterior == null) {
            frente = mejor.getSiguiente();
        } else {
            mejorAnterior.setSiguiente(mejor.getSiguiente());
        }

        return mejor.getCliente();
    }

    // Muestra los clientes que están actualmente en espera, en orden de llegada
    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("No hay clientes en espera.");
            return;
        }

        NodoCola actual = frente;
        int posicion = 1;

        while (actual != null) {
            System.out.println(posicion + ". " + actual.getCliente().getNombre() +
                    " (Prioridad: " + actual.getCliente().getPrioridadTexto() + ")");
            actual = actual.getSiguiente();
            posicion++;
        }
    }
}

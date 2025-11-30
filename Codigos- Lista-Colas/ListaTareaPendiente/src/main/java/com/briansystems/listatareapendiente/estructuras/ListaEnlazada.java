package com.briansystems.listatareapendiente.estructuras;

public class ListaEnlazada<T> {

    private Nodo<T> cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        Nodo<T> actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nuevo;
    }

    public void eliminar(int index) {
        if (cabeza == null) return;

        if (index == 0) {
            cabeza = cabeza.siguiente;
            return;
        }

        Nodo<T> actual = cabeza;
        int contador = 0;

        while (actual != null && contador < index - 1) {
            actual = actual.siguiente;
            contador++;
        }

        if (actual != null && actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
        }
    }
}

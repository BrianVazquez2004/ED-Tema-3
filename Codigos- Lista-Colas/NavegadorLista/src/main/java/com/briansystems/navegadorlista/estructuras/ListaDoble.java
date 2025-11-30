package com.briansystems.navegadorlista.estructuras;

public class ListaDoble<T> {

    private NodoDoble<T> actual;

    public void visitar(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);

        if (actual != null) {
            nuevo.anterior = actual;
            actual.siguiente = nuevo;
        }

        actual = nuevo;
    }

    public T atras() {
        if (actual != null && actual.anterior != null) {
            actual = actual.anterior;
            return actual.dato;
        }
        return null;
    }

    public T adelante() {
        if (actual != null && actual.siguiente != null) {
            actual = actual.siguiente;
            return actual.dato;
        }
        return null;
    }

    public T getActual() {
        return (actual != null) ? actual.dato : null;
    }
}

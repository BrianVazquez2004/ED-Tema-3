package com.briansystems.listatareapendiente;

import com.briansystems.listatareapendiente.estructuras.ListaEnlazada;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class TareaController {

    @FXML
    private TextField txtTarea;

    @FXML
    private Button btnAgregar;

    @FXML
    private Button btnEliminar;

    @FXML
    private ListView<String> listaTareas;

    private ListaEnlazada<String> lista = new ListaEnlazada<>();

    @FXML
    public void initialize() {}

    @FXML
    private void agregarTarea() {
        String tarea = txtTarea.getText().trim();
        if (!tarea.isEmpty()) {
            lista.agregar(tarea);
            listaTareas.getItems().add(tarea);
            txtTarea.clear();
        }
    }

    @FXML
    private void eliminarTarea() {
        int index = listaTareas.getSelectionModel().getSelectedIndex();
        if (index >= 0) {
            lista.eliminar(index);
            listaTareas.getItems().remove(index);
        }
    }
}

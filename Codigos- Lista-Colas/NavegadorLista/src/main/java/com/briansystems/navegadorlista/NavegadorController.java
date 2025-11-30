package com.briansystems.navegadorlista;

import com.briansystems.navegadorlista.estructuras.ListaDoble;
import com.briansystems.navegadorlista.estructuras.NodoDoble;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class NavegadorController {

    @FXML
    private TextField txtUrl;

    @FXML
    private Button btnVisitar;

    @FXML
    private Button btnAtras;

    @FXML
    private Button btnAdelante;

    @FXML
    private Label lblPaginaActual;

    private ListaDoble<String> historial = new ListaDoble<>();

    @FXML
    public void initialize() {
        lblPaginaActual.setText("Sin página cargada");
    }

    @FXML
    private void visitarPagina() {
        String url = txtUrl.getText().trim();
        if (!url.isEmpty()) {
            historial.visitar(url);
            lblPaginaActual.setText("Visitando: " + url);
            txtUrl.clear();
        }
    }

    @FXML
    private void irAtras() {
        String pagina = historial.atras();
        if (pagina != null) {
            lblPaginaActual.setText("Atrás: " + pagina);
        } else {
            lblPaginaActual.setText("No hay más páginas atrás");
        }
    }

    @FXML
    private void irAdelante() {
        String pagina = historial.adelante();
        if (pagina != null) {
            lblPaginaActual.setText("Adelante: " + pagina);
        } else {
            lblPaginaActual.setText("No hay páginas adelante");
        }
    }
}

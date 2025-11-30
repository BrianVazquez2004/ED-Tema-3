package com.briansystems.pilaprograma;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

public class MainController {

    @FXML private TextField inputHistorial;
    @FXML private TextArea displayHistorial;
    @FXML private Button btnAddHistorial;
    @FXML private Button btnUndo;

    @FXML private TextField inputDocumento;
    @FXML private Button btnEnqueueDoc;
    @FXML private Button btnDequeueDoc;
    @FXML private TextArea displayImpresion;

    private Stack<String> pilaHistorial = new Stack<>();
    private Queue<String> colaImpresion = new LinkedList<>();

    @FXML
    public void initialize() {

        btnAddHistorial.setOnAction(e -> {
            String val = inputHistorial.getText();
            if (!val.isEmpty()) {
                pilaHistorial.push(val);
                inputHistorial.clear();
                actualizarHistorial();
            }
        });

        btnUndo.setOnAction(e -> {
            if (!pilaHistorial.isEmpty()) {
                pilaHistorial.pop();
                actualizarHistorial();
            }
        });

        btnEnqueueDoc.setOnAction(e -> {
            String doc = inputDocumento.getText();
            if (!doc.isEmpty()) {
                colaImpresion.add(doc);
                inputDocumento.clear();
                actualizarImpresion();
            }
        });

        btnDequeueDoc.setOnAction(e -> {
            if (!colaImpresion.isEmpty()) {
                colaImpresion.poll();
                actualizarImpresion();
            }
        });
    }

    private void actualizarHistorial() {
        displayHistorial.setText(pilaHistorial.toString());
    }

    private void actualizarImpresion() {
        displayImpresion.setText(colaImpresion.toString());
    }
}

package com.briansystems.ejemplocolas.app;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

public class MainController {


    @FXML
    private TextField inputStackField;

    @FXML
    private TextArea stackDisplay;

    @FXML
    private TextField inputQueueField;

    @FXML
    private TextArea queueDisplay;

    // Estructuras
    private Stack<String> stack = new Stack<>();
    private Queue<String> queue = new LinkedList<>();

    // Métodos que pide el FXML

    @FXML
    public void handlePush(ActionEvent event) {
        String val = inputStackField.getText();
        if (!val.isEmpty()) {
            stack.push(val);
            inputStackField.clear();
            updateStackDisplay();
        }
    }

    @FXML
    public void handlePop(ActionEvent event) {
        if (!stack.isEmpty()) {
            stack.pop();
            updateStackDisplay();
        }
    }

    @FXML
    public void handleEnqueue(ActionEvent event) {
        String val = inputQueueField.getText();
        if (!val.isEmpty()) {
            queue.add(val);
            inputQueueField.clear();
            updateQueueDisplay();
        }
    }

    @FXML
    public void handleDequeue(ActionEvent event) {
        if (!queue.isEmpty()) {
            queue.poll();
            updateQueueDisplay();
        }
    }

    private void updateStackDisplay() {
        stackDisplay.setText(stack.toString());
    }

    private void updateQueueDisplay() {
        queueDisplay.setText(queue.toString());
    }
}

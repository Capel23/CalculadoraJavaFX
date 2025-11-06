package org.example.calculadorajavafx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculadoraController {

    @FXML
    private TextField display;

    private double num1 = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    @FXML
    private void handleNumberAction(javafx.event.ActionEvent event) {
        Button btn = (Button) event.getSource();
        String value = btn.getText();

        if (startNewNumber) {
            display.setText(value);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + value);
        }
    }

    @FXML
    private void handleDecimalAction(javafx.event.ActionEvent event) {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    @FXML
    private void handleOperatorAction(javafx.event.ActionEvent event) {
        Button btn = (Button) event.getSource();
        String newOperator = btn.getText();

        if (!operator.isEmpty() && !startNewNumber) {
            handleEqualsAction(null); // Ejecuta la operación pendiente antes de cambiar el operador
        }

        operator = newOperator;
        num1 = Double.parseDouble(display.getText());
        startNewNumber = true;
    }

    @FXML
    private void handleEqualsAction(javafx.event.ActionEvent event) {
        if (operator.isEmpty()) return;

        double num2 = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    display.setText("Error");
                    operator = "";
                    startNewNumber = true;
                    return;
                }
                break;
        }

        display.setText(String.valueOf(result));
        operator = "";
        startNewNumber = true;
    }

    @FXML
    private void handleClearAction(javafx.event.ActionEvent event) {
        display.setText("0");
        num1 = 0;
        operator = "";
        startNewNumber = true;
    }
}
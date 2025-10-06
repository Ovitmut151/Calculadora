package com.example.calculadora;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {

    @FXML
    private TextField display;

    private double num1 = 0;
    private double num2 = 0;
    private String operator = "";
    private boolean start = true;

    @FXML
    public void processNumber(ActionEvent event) {
        if (start) {
            display.clear();
            start = false;
        }
        display.appendText(((Button) event.getSource()).getText());
    }

    @FXML
    public void processOperator(ActionEvent event) {
        String value = ((Button) event.getSource()).getText();

        if ("=".equals(value)) {
            if (!operator.isEmpty()) {
                num2 = Double.parseDouble(display.getText().replace(',', '.'));
                double result = calculate(num1, num2, operator);
                display.setText(formatResult(result));
                operator = "";  // Reseteamos el operador
                start = true;   // Permitir nuevo número
            }
        } else if (operator.isEmpty()) {
            operator = value;
            num1 = Double.parseDouble(display.getText().replace(',', '.'));
            start = true; // Permite ingresar el segundo número
        }
    }

    @FXML
    public void processMiscOperator(ActionEvent event) {
        String value = ((Button) event.getSource()).getText();
        switch (value) {
            case "AC":
                resetCalculator();
                break;
            case "+/-":
                toggleSign();
                break;
            case "%":
                // Calculamos el porcentaje del número actual sin cambiar el operador
                double valor = Double.parseDouble(display.getText().replace(',', '.'));
                double resultado = valor * 10 / 100;
                display.setText(formatResult(resultado));
                num1 = resultado;  // Guardamos el resultado en num1 para futuras operaciones
                operator = "";     // Reseteamos el operador para permitir más cálculos
                start = true;      // Permite continuar con el siguiente número
                break;
            case "<-":
                backspace();
                break;
            case ",":
                if (!display.getText().contains(",")) {
                    display.appendText(",");
                }
                start = false;
                break;
        }
    }

    private double calculate(double n1, double n2, String op) {
        switch (op) {
            case "+": return n1 + n2;
            case "-": return n1 - n2;
            case "x": return n1 * n2;
            case "/": return (n2 == 0) ? 0 : n1 / n2;
            default: return 0;
        }
    }

    private String formatResult(double result) {
        return result == (long) result ? String.format("%d", (long) result) : String.format("%,.4f", result).replace('.', ',');
    }

    private void resetCalculator() {
        display.setText("0");
        operator = "";
        num1 = 0;
        num2 = 0;
        start = true;
    }

    private void toggleSign() {
        double currentValue = Double.parseDouble(display.getText().replace(',', '.'));
        display.setText(formatResult(-currentValue));
    }

    private void backspace() {
        String currentText = display.getText();
        if (currentText.length() > 1) {
            display.setText(currentText.substring(0, currentText.length() - 1));
        } else {
            display.setText("0");
            start = true;
        }
    }
}

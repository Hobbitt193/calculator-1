package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Calculater {

    @FXML //text field 
    private TextField sda;
    private double firstNumber = 0;
    private String operator = "";
    private boolean newNumber = true;

    // ── Expression evaluator ──────────────────────────────────────
    private int pos;
    private String expr;

    private double evaluate(String input) {
        expr = input.replaceAll("\\s+", "");
        pos  = 0;
        return parseAddSub();
    }

    private double parseAddSub() {
        double val = parseMulDiv();
        while (pos < expr.length()) {
            char op = expr.charAt(pos);
            if (op != '+' && op != '-') break;
            pos++;
            double right = parseMulDiv();
            val = (op == '+') ? val + right : val - right;
        }
        return val;
    }

    private double parseMulDiv() {
        double val = parsePrimary();
        while (pos < expr.length()) {
            char op = expr.charAt(pos);
            if (op != '*' && op != '/') break;
            pos++;
            double right = parsePrimary();
            if (op == '/') {
                if (right == 0) throw new ArithmeticException("zero");
                val /= right;
            } else {
                val *= right;
            }
        }
        return val;
    }

    private double parsePrimary() {
        if (pos < expr.length() && expr.charAt(pos) == '(') {
            pos++;
            double val = parseAddSub();
            if (pos < expr.length() && expr.charAt(pos) == ')') pos++;
            return val;
        }
        int start = pos;
        while (pos < expr.length() &&
               (Character.isDigit(expr.charAt(pos)) || expr.charAt(pos) == '.')) pos++;
        return Double.parseDouble(expr.substring(start, pos));
    }

    // ── haalt () ─────────────────────────────────────────────────
    @FXML
    private void haalt(ActionEvent event) {
        Button btn     = (Button) event.getSource();
        String btnText = btn.getText();

        if (newNumber && btnText.equals("(")) {
            sda.setText("(");
        } else {
            sda.appendText(btnText);
        }
        newNumber = false;
    }

    // ── hasah bolgoh +/- ─────────────────────────────────────────
    @FXML
    private void hasahbolgoh(ActionEvent event) {
        if (!sda.getText().isEmpty()) {
            double num = Double.parseDouble(sda.getText());
            num = -num;
            sda.setText(String.valueOf(num));
        }
    }

    // ── kvadrat bolgoh x^2 ───────────────────────────────────────
    @FXML
    private void kavdrat(ActionEvent event) {
        if (!sda.getText().isEmpty()) {
            double num = Double.parseDouble(sda.getText());
            sda.setText(String.valueOf(num * num));
        }
    }

    // ── ustgah bolgoh C 1eer ustgana ─────────────────────────────
    @FXML
    private void negustgah(ActionEvent event) {
        String text = sda.getText();
        if (!text.isEmpty()) {
            sda.setText(text.substring(0, text.length() - 1));
        }
    }

    // ── uildel hiih operatoruud + - * / ──────────────────────────
    @FXML
    private void nemhas(ActionEvent event) {
        Button btn  = (Button) event.getSource();
    String text = sda.getText().trim();
    if (text.isEmpty()) return;

    // Хаалт агуулсан бол evaluate хийхгүй, зүгээр оператор нэм
    if (text.contains("(") || text.contains(")")) {
        operator = btn.getText();
        sda.appendText(" " + operator + " ");
        newNumber = false; // ← true байсныг false болголоо
        return;
    }

    // Энгийн тооцоо
    try {
        if (text.contains(" ")) {
            firstNumber = Double.parseDouble(text.split(" ")[0]);
        } else {
            firstNumber = Double.parseDouble(text);
        }
        operator = btn.getText();
        sda.setText(firstNumber + " " + operator + " ");
        newNumber = true;
    } catch (NumberFormatException e) {
        sda.setText("Error");
    }
    }

    // ── tentsuu hiih = button ─────────────────────────────────────
    @FXML
    private void tentsuu(ActionEvent event) {
        String text = sda.getText().trim();
        if (text.isEmpty()) return;

        // Хаалт агуулсан бол evaluate-ээр бод
        if (text.contains("(") || text.contains(")")) {
            text = text.replaceAll("[+\\-*/]\\s*$", "").trim();
            try {
                double result = evaluate(text);
                if (result == (int) result) {
                    sda.setText(String.valueOf((int) result));
                } else {
                    sda.setText(String.valueOf(result));
                }
            } catch (ArithmeticException e) {
                sda.setText("Тэгд хуваах боломжгүй");
            } catch (Exception e) {
                sda.setText("Алдаа");
            }
            operator  = "";
            newNumber = true;
            return;
        }

        // Энгийн тооцоо
        if (operator.isEmpty()) return;

        double secondNumber = Double.parseDouble(sda.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                } else {
                    sda.setText("Aldaa");
                    return;
                }
                break;
        }

        if (result == (int) result) {
            sda.setText(String.valueOf((int) result));
        } else {
            sda.setText(String.valueOf(result));
        }

        operator  = "";
        newNumber = true;
    }

    // ── toonuud 0-9 ──────────────────────────────────────────────
    @FXML
    private void toonuud(ActionEvent event) {
        Button btn   = (Button) event.getSource();
        String value = btn.getText();

        if (newNumber) {
            sda.setText(value);
            if (!value.equals("0")) {
                newNumber = false;
            }
        } else {
            if (sda.getText().equals("0") && value.equals("0")) {
                return;
            }
            sda.appendText(value);
        }
    }

    // ── ustgah C ─────────────────────────────────────────────────
    @FXML
    private void ustgah(ActionEvent event) {
        sda.setText("");
        firstNumber = 0;
        operator    = "";
        newNumber   = true;
    }
}
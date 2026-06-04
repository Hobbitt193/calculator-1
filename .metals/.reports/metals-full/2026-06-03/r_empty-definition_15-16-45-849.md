error id: file:///C:/Users/user/OneDrive/Desktop/tusul/toonii%20mashin/cal/src/main/java/com/example/Calculater.java:_empty_/Button#
file:///C:/Users/user/OneDrive/Desktop/tusul/toonii%20mashin/cal/src/main/java/com/example/Calculater.java
empty definition using pc, found symbol in pc: _empty_/Button#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 434
uri: file:///C:/Users/user/OneDrive/Desktop/tusul/toonii%20mashin/cal/src/main/java/com/example/Calculater.java
text:
```scala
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

    @FXML // haalt ()
    private void haalt(ActionEvent event) {
        @@Button btn = (Button) event.getSource();

    if (newNumber && btn.getText().equals("(")) {
        sda.setText("(");
    } else {
        sda.appendText(btn.getText());
    }
    
    newNumber = false;

    }

    @FXML // hasah bolgoh +/-
    private void hasahbolgoh(ActionEvent event) {
        if (!sda.getText().isEmpty()) {
            double num = Double.parseDouble(sda.getText());
            num = -num;
            sda.setText(String.valueOf(num));
        }

    }

    @FXML // kvadrat bolgoh x^2
    private void kavdrat(ActionEvent event) {
        if (!sda.getText().isEmpty()) {
            double num = Double.parseDouble(sda.getText());
            sda.setText(String.valueOf(num * num));
        }

    }

    @FXML // ustgah bolgoh C 1eer ustgana
    private void negustgah(ActionEvent event) {
        String text = sda.getText();
        if (!text.isEmpty()) {
            sda.setText(text.substring(0, text.length() - 1));
        }

    }

    @FXML // uildel hiih operatoruud + - * /
    private void nemhas(ActionEvent event) {
        
    Button btn = (Button) event.getSource();

    if (!sda.getText().isEmpty()) {
        
        String currentText = sda.getText();
        
        try {
            
            if (currentText.contains(" ")) {
                firstNumber = Double.parseDouble(currentText.split(" ")[0]);
            } else {
                firstNumber = Double.parseDouble(currentText);
            }
            
            operator = btn.getText(); 
            sda.setText(firstNumber + " " + operator + " "); 
            newNumber = true; 
            
        } catch (NumberFormatException e) {
            
            sda.setText("Aldaa");
        }
    }
        
    }

    @FXML // tentsuu hiih = button
    private void tentsuu(ActionEvent event) {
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

        operator = "";
        newNumber = true;
    

    }

    @FXML // toonuud 0-9
    private void toonuud(ActionEvent event) {
        Button btn = (Button) event.getSource();
        String value = btn.getText();

        if (newNumber) {
            sda.setText(value);
            if (!value.equals("0")) {
                newNumber = false;
            }
            
        } else {
            if (sda.getText().equals("0") && value.equals("0")){
                return;
            }
            sda.appendText(value);
        }
    

    }

    @FXML
    private void ustgah(ActionEvent event) {
        sda.setText("");
        firstNumber = 0;
        operator = "";
        newNumber = true;

    }

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Button#
package com.example.examen2b;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.TextField;


public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    private Label resultado;
    @FXML
    private TextField txt1;
    @FXML
    private TextField txt2;
    @FXML
    private Circle circle;
    @FXML
    private Rectangle rectangle;
    @FXML
    private Rectangle square;

    @FXML
    protected void onCircleClick(){
        circle.setVisible(true);
        rectangle.setVisible(false);
        square.setVisible(false);
        txt2.setVisible(false);
        txt1.setVisible(true);
    }
    @FXML
    protected void onSquareClick(){
        circle.setVisible(false);
        rectangle.setVisible(false);
        square.setVisible(true);
        txt2.setVisible(false);
        txt1.setVisible(true);
    }
    @FXML
    protected void onRectangleClick(){
        circle.setVisible(false);
        rectangle.setVisible(true);
        square.setVisible(false);
        txt2.setVisible(true);
        txt1.setVisible(true);
    }
    @FXML
    protected void onClearClick(){
        circle.setVisible(false);
        rectangle.setVisible(false);
        square.setVisible(false);
        txt2.setVisible(false);
        txt1.setVisible(false);
        resultado.setText(String.valueOf(0));
    }
    @FXML
    protected void onCalculateClick(){
        Double alt;
        double num1;
        double area = 0;
        alt = Double.parseDouble(txt2.getText());
        num1 = Double.parseDouble(txt1.getText());
        if (circle.isVisible()){
            area = 3.14 * (num1 * num1);
        } else if (rectangle.isVisible()) {
            area = num1 * alt;
        } else
            area = num1 * num1;
        resultado.setText(String.valueOf(area));
        if (area < 0){
            resultado.setText(String.valueOf("Error: Datos Invalidos"));
        }

    }






}

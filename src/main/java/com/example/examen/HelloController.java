package com.example.examen;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class HelloController {
    @FXML
    private Label mensajeError;

    @FXML
    private Circle circulo;

    @FXML
    private Rectangle rec;

    @FXML
    private Rectangle cuadrado;

    @FXML
    private TextField campo1;

    @FXML
    private TextField campo2;

    @FXML
    private TextField resultado;

    private String figuraActual = "";
@FXML
    protected void onCirculo(){

            circulo.setVisible(true);
            rec.setVisible(false);
            cuadrado.setVisible(false);
            campo2.setDisable(true); // no se usa altura
            figuraActual = "circulo";
    }
@FXML
    protected void onRec(){
        rec.setVisible(true);
        circulo.setVisible(false);
        cuadrado.setVisible(false);
        campo2.setDisable(false);
        figuraActual = "rectangulo";
    }
@FXML
    protected void onCuadrado(){
        cuadrado.setVisible(true);
        rec.setVisible(false);
        circulo.setVisible(false);
        campo2.setDisable(true);
        figuraActual = "cuadrado";
    }
    @FXML
    protected void calcularArea() {
        mensajeError.setText("Error");

            double valor1 = Double.parseDouble(campo1.getText());
            double valor2 = Double.parseDouble(campo2.getText());
            double area = 0;

            switch (figuraActual) {
                case "circulo":

                    break;

                case "rectangulo":

                    if (valor1 == 0 || valor2 == 0) {

                        return;
                    }
                    area = valor1 * valor2;
                    break;

                case "cuadrado":

                    if (valor1 == 0 || valor2 == 0){
                        return;
                    }

                    area = valor1 * valor2;
                    break;

                default:

                    return;
            }

            resultado.setText(String.format("El resultado es", area));

        }
    }





package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        Label label = new Label("Negro");//creo la etiqueta y boton
        Button button = new Button("Cambiar color");

        button.setOnAction(event -> label.setText("Rojo"));
        //con set text hago que cambie el texto del label con el boton setonaction

        VBox vbox = new VBox(10, label, button);//lo ordeno verticalmente

        Scene scene = new Scene(vbox, 300, 150);
        primaryStage.setTitle("Eje 17 - Cambiar etiqueta");
        primaryStage.setScene(scene);
        primaryStage.show();//creo la escena, la titulo, le asigno la ventana y doy visibilidad
    }

    public static void main(String[] args) {
        launch(args); //metodo de aplication para arrancar el programa
    }
}
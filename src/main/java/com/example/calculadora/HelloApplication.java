package com.example.calculadora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));
        primaryStage.setTitle("Calculadora");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
        primaryStage.setWidth(338);
        primaryStage.setHeight(540);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
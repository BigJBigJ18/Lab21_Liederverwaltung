package com.example.lab21_liederverwaltungv3;

import com.example.lab21_liederverwaltungv3.view.LVPane;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Scene scene = new Scene(new LVPane(stage), 320, 240);
        stage.setTitle("Medienverwaltung");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
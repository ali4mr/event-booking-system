package com.example.finalproject;
import Eventsys.*;
import Eventsys.LogIn;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    private static Stage stg;
    Database db = new Database();
    @Override
    public void start(Stage stage) throws IOException {
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400 );
        stage.setTitle("Degla Events");
        stage.setScene(scene);
        stage.show();


    }
    public static void changeScene(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxml));
        Parent pane = loader.load();
        stg.getScene().setRoot(pane);
    }

    public static void main(String[] args) {
        launch();

    }


}
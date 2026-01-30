package com.maisonneuve.neonjavafx;

import com.maisonneuve.neonjavafx.util.DatabaseConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException{
        DatabaseConnection.initDatabase();
        FXMLLoader fxmlloader = new FXMLLoader(MainApp.class.getResource("product-view.fxml"));
        Scene scene = new Scene(fxmlloader.load(),500,500);
        stage.setTitle("Exerci connexion a la base de donne");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}

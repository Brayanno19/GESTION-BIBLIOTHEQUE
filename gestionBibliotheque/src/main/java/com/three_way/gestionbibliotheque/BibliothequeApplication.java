package com.three_way.gestionbibliotheque;

import com.three_way.gestionbibliotheque.database.DataBase;
import com.three_way.gestionbibliotheque.database.InitDB;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;

public class BibliothequeApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        try{
            // charger le fichier base de donnée
            InitDB.initialize();
            FXMLLoader fxmlLoader = new FXMLLoader(BibliothequeApplication.class.getResource("bibliotheque-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 320, 240);
            stage.setTitle("Gestion-bibliotheque");
            stage.setScene(scene);
            stage.setMinHeight(800);
            stage.setMinWidth(600);
            stage.show();
        }
        catch (Exception e)
        {
            System.err.println("Erreur lors du chargement de la page d'acceuil");
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        launch();
    }
}
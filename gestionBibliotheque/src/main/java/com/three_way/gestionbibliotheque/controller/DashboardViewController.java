package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entites.Livres;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.layout.StackPane;

public class DashboardViewController {
@FXML private ComboBox<String> bibliothequeComboBox;
@FXML private StackPane mainContentPane;

@FXML
public  void initialize()
{
    if (bibliothequeComboBox != null)
    {
        bibliothequeComboBox.getItems().addAll(
                "Gérer livres",
                "Gérer catégories",
                "Exemplaires Stocks"
        );

        bibliothequeComboBox.setOnAction(event -> {
            String select = bibliothequeComboBox.getValue();
            if (select==null) return;
            switch (select)
            {
                case "Gérer livres":
                    laodView("/com/three_way/gestionbibliotheque/gerer-livre-view.fxml");
                    break;
                case "Gérer catégories":
                    laodView("/com/three_way/gestionbibliotheque/gerer-categorie-view.fxml");
                    break;
                case "Exemplaires Stocks":
                    laodView("/com/three_way/gestionbibliotheque/exemplaire-view.fxml");
            }
        });
    }

}

private void laodView(String path)
{
    try
    {
        Parent view = FXMLLoader.load(getClass().getResource(path));
        mainContentPane.getChildren().setAll(view); // chagement de la vue dans le stackPane qui est reserver pour l'affichage dynamique
    }catch (Exception e)
    {
        e.printStackTrace();
    }
}
}

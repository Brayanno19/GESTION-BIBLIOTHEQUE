package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entites.Livres;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class DashboardViewController {
    @FXML private ComboBox<String> bibliothequeComboBox;
    @FXML private StackPane mainContentPane;
    @FXML private MenuButton logoutMenuButton;
    @FXML private MenuItem closeButton;
    @FXML private ComboBox<String> empruntComboBox;

    private Object currentController; // se souvenir du controller courent

    @FXML
    public  void initialize()
    {
        if (bibliothequeComboBox != null)
        {
            /*bibliothequeComboBox.getItems().addAll(
                    "Gérer livres",
                    "Gérer catégories",
                    "Exemplaires Stocks"
            );*/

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

        if (logoutMenuButton !=null)
        {
            closeButton.setOnAction(event -> {
                if(AlertHelper.showConfirmation("Quitter","Voulez-vous vraiment sortir ?"))
                {
                    Platform.exit();
                }
                else{
                    return;
                }
            });
        }

    }

    private void laodView(String path)
    {
        if (currentController instanceof ExemplaireViewController){
            ((ExemplaireViewController) currentController).stopRechercheService();
        }

        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Parent view = loader.load();
            currentController = loader.getController();

            mainContentPane.getChildren().setAll(view); // chagement de la vue dans le stackPane qui est reserver pour l'affichage dynamique
        }catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @FXML
    public void chargerPageRapport(){
        laodView("/com/three_way/gestionbibliotheque/rapport-view.fxml");
    }
}

package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Categories;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AjouterCategorieViewController {

    @FXML private TextField nonCategorie;
    @FXML private TextArea descriptionField;

    private ObservableList<Categories> categoriesObservableList;

    @FXML
    public void ajouterCategorie(ActionEvent event)
    {
        try {
            if (nonCategorie.getText().isEmpty() || descriptionField.getText().isEmpty())
            {
                AlertHelper.showWarning("Champs manquant","Veuillez remplir tous les champs");
                return;
            }

            Categories categories = new Categories(nonCategorie.getText().toString(),descriptionField.getText().toString());
            CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
            int categorieId = categorieServiceDAO.newCategorie(categories);
            if (categorieId != -1)
            {
                categories.setCategorieId(categorieId);
                categoriesObservableList.add(categories); // mettre a jour le tableView
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.close(); // fermé la fenetre

                AlertHelper.AfficheInfo("Nouvelle categorie","Vous venez d'ajouter une nouvelle categorie");
            }
            else {

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.close(); // fermé la fenetre

                AlertHelper.afficheError("Erreur d'enregistrement","Une erreur a causé l'echec de l'enregistrement");
            }
        }catch (Exception e){
            System.err.println("Erreur lors de l'ajout de la categorie");
            e.printStackTrace();
        }
    }

    @FXML
    public void annuler()
    {
        Stage stage = (Stage) nonCategorie.getScene().getWindow();
        stage.close();
    }

    public void setChangeObervableListe(ObservableList<Categories> categoriesObservableList){
        this.categoriesObservableList = categoriesObservableList;
    }
}

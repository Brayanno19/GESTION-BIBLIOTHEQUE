package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Categories;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class AjouterCategorieViewController {

    @FXML private TextField nonCategorie;
    @FXML private TextArea descriptionField;
    @FXML
    public void ajouterCategorie()
    {
        try {
            if (nonCategorie.getText().isEmpty() || descriptionField.getText().isEmpty())
            {
                AlertHelper.showWarning("Champs manquant","Veuillez remplir tous les champs");
                return;
            }

            Categories categories = new Categories(nonCategorie.getText().toString(),descriptionField.getText().toString());
            CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
            if (categorieServiceDAO.newCategorie(categories))
            {
                AlertHelper.AfficheInfo("Nouvelle categorie","Vous venez d'ajouter une nouvelle categorie");
            }
            else {
                AlertHelper.afficheError("Erreur d'enregistrement","Une erreur a causé l'echec de l'enregistrement");
                return;
            }
        }catch (Exception e){
            System.err.println("Erreur lors de l'ajout de la categorie");
            e.printStackTrace();
        }
    }

    @FXML
    public void annuler()
    {

    }
}

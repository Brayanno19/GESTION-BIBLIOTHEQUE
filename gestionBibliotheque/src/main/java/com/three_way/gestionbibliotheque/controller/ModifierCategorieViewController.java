package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Categories;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ModifierCategorieViewController {
    @FXML private TextField nomField;
    @FXML private TextArea descriptionField;

    private Categories categorieSelectionner;
    private CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();

    public void initialise(Categories categories)
    {
        categorieSelectionner= categories;
        nomField.setText(categories.getNom_categorie());
        descriptionField.setText(categories.getDescription_categorie());
    }

    @FXML
    public void modifierCategorie(ActionEvent event)
    {
        String nom = nomField.getText();
        String dest = descriptionField.getText();

        if (nom.isEmpty() || dest.isEmpty())
        {
            AlertHelper.showWarning("Champs manquant","Veuillez remplir tous les champs");
            return;
        }

        if (categorieServiceDAO.modifierCategorie(new Categories(categorieSelectionner.getCategorieId(),nom,dest,categorieSelectionner.getNombre_livre())))
        {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();

            AlertHelper.AfficheInfo("Modification","Les informations de la catégorie ont été mis à jour");
        }else {

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
            AlertHelper.afficheError("Echec de la modification","Une erreur inatendus a causer l'echec de la modification. Veuillez reessayez");
        }
    }

    @FXML
    public void onCancel()
    {
        Stage stage = (Stage) nomField.getScene().getWindow();
        stage.close();
    }
}

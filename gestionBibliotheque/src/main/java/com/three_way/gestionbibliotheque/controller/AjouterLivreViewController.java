package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entiteService.GererLivreServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Livres;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AjouterLivreViewController {
    @FXML private TextField titreField;
    @FXML private TextField sousTitreField;
    @FXML private TextField auteurField;
    @FXML private TextField anneeField;
    @FXML private TextField editeurField;
    @FXML private TextField langueField;
    @FXML private TextField nombrePageField;
    @FXML private TextArea resumeField;
    @FXML private ComboBox<String> categorieComboBox;
    @FXML private TextField nombreExemplaireField;

    @FXML
    public void initialize() {
        CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
        categorieComboBox.getItems().addAll(categorieServiceDAO.getAllNameCategorie());
    }

    @FXML
    public void ajouterLivre()
    {
        try
        {

            GererLivreServiceDAO gererLivreServiceDAO = new GererLivreServiceDAO();
            Livres livres = new Livres(
                    titreField.getText(),
                    sousTitreField.getText(),
                    auteurField.getText(),
                    anneeField.getText(),
                    editeurField.getText(),
                    langueField.getText(),
                    Integer.parseInt(nombrePageField.getText()),
                    categorieComboBox.getValue(),
                    resumeField.getText(),
                    Integer.parseInt(nombreExemplaireField.getText())
            );
            if (gererLivreServiceDAO.ajouterLivre(livres))
            {
                CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
                categorieServiceDAO.incrementNombreLivre(livres.getNomCategorie());
                AlertHelper.AfficheInfo("Nouveau livre","Livre ajouter avec success");
                Stage stage = (Stage) titreField.getScene().getWindow();
                stage.close();
            }
            else {
                AlertHelper.afficheError("Echec de l'ajout","Une erreur est survenu lors de l'opération");
                return;
            }
        }catch (Exception e)
        {
            System.err.println("Erreur lors de l'ajout du livre");
            e.printStackTrace();
        }
    }

    @FXML
    public  void annuler()
    {
        Stage stage = (Stage) titreField.getScene().getWindow();
        stage.close();
    }
}

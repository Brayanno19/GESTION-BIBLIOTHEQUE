package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.GererLivreServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Livres;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ModifierLivreViewController {
    @FXML private TextField titreField;
    @FXML private TextField sousTitreField;
    @FXML private TextField auteurField;
    @FXML private TextField anneeField;
    @FXML private TextField editeurField;
    @FXML private TextField langueField;
    @FXML private TextField nombrePagesField;
    @FXML private TextArea resumeField;
    @FXML private ComboBox<String> categorieComboBox;

    private Livres livreSelectionner;

    public void initData(Livres livre) {
        this.livreSelectionner = livre;
        titreField.setText(livre.getTitre());
        sousTitreField.setText(livre.getSousTitre());
        auteurField.setText(livre.getAuteurPrincipale());
        anneeField.setText(String.valueOf(livre.getAnneePublication()));
        editeurField.setText(livre.getEditeur());
        langueField.setText(livre.getLangue());
        nombrePagesField.setText(String.valueOf(livre.getNombrePage()));
        resumeField.setText(livre.getResume());
        categorieComboBox.setValue(livre.getNomCategorie());
    }

    @FXML
    public void modifier(ActionEvent event)
    {
        String titre = titreField.getText();
        String sousTitre = sousTitreField.getText();
        String auteur = auteurField.getText();
        String annee =  anneeField.getText();
        String editeur = editeurField.getText();
        String langue = langueField.getText();
        int nombrePage = Integer.parseInt(nombrePagesField.getText());
        String resumer = resumeField.getText();
        String categorie = categorieComboBox.getValue();

        if (titre.isEmpty() || sousTitre.isEmpty() || auteur.isEmpty() || annee.isEmpty() ||  editeur.isEmpty() || langue.isEmpty() || categorie.isEmpty())
        {
            AlertHelper.showWarning("Champs manquants","Veuillez remplir tous les champs");
            return;
        }

        Livres livres1 = new Livres(
                livreSelectionner.getId(),
                titre,
                sousTitre,
                auteur,
                annee,
                editeur,
                langue,
                nombrePage,
                categorie,
                resumer,
                livreSelectionner.getNombreExemplaire()
        );

        GererLivreServiceDAO serviceDAO = new GererLivreServiceDAO();
        if (serviceDAO.modifierLivre(livres1))
        {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
            AlertHelper.AfficheInfo("Modification effectuer ","Vous venez de modofier avec success les information du livre");
        }
        else {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
            AlertHelper.afficheError("Echec de l'opération"," Une erreur est survenue et a causé l'echec de l'opération");
        }
    }

    @FXML
    public void onCancel()
    {
        Stage stage = (Stage) titreField.getScene().getWindow();
        stage.close();
    }
}

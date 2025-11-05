package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entites.Livres;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class InfoLivreController {

    @FXML
    private Label titreLabel;

    @FXML
    private Label sousTitreLabel;

    @FXML
    private Label auteurPrincipaleLabel;

    @FXML
    private Label anneePublicationLabel;

    @FXML
    private Label editeurLabel;

    @FXML
    private Label langueLabel;

    @FXML
    private Label resumeLabel;

    @FXML
    private Label dateAjoutLabel;

    @FXML
    private Label nombreExemplaireLabel;

    public void initialisation(Livres livres)
    {
        titreLabel.setText(livres.getTitre());
        sousTitreLabel.setText(livres.getSousTitre());
        auteurPrincipaleLabel.setText(livres.getAuteurPrincipale());
        anneePublicationLabel.setText(livres.getAnneePublication());
        editeurLabel.setText(livres.getEditeur());
        langueLabel.setText(livres.getLangue());
        resumeLabel.setText(livres.getResume());
        dateAjoutLabel.setText(livres.getDateAjout());
        nombreExemplaireLabel.setText(String.valueOf(livres.getNombreExemplaire()));  // Convertit l'entier en String
    }

    @FXML
    public void sortir(ActionEvent event){
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}

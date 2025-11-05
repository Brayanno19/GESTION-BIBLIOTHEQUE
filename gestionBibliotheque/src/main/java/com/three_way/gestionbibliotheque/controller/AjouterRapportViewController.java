package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.GererRapportServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Rapport;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AjouterRapportViewController {

    @FXML private TextField titreField;
    @FXML private TextField auteurField;
    @FXML private TextField moduleField;
    @FXML private TextField noteField;
    @FXML private ComboBox<String> niveauComboBox;

    private ObservableList tempListeObservable;

    public void setTempListeObservable(ObservableList observable){
        this.tempListeObservable = observable;
    }

    @FXML
    public void ajouterRapport(ActionEvent event){
        try{
            String niveau = niveauComboBox.getValue();
            if (niveau == null || niveau.isEmpty()){
                AlertHelper.showWarning("Champ niveau obligatoire","Veuiller selectionner un niveau dans la liste");
                return;
            }

            String titre = titreField.getText().trim();
            String auteur = auteurField.getText();
            String module = moduleField.getText();
            int note = noteField.getText().isEmpty() == true ? 0 : Integer.parseInt(noteField.getText().trim());

            if (titre.isEmpty() || auteur.isEmpty() || module.isEmpty()){
                AlertHelper.showWarning("Champs vide","Veuiller remplir les champs qui porte une etoile");
                return;
            }

            GererRapportServiceDAO gererRapport = new GererRapportServiceDAO();

            int idRapport = gererRapport.ajouterRapport(new Rapport(
                    niveau,
                    titre,
                    auteur,
                    module,
                    note
            ));

            if(idRapport != -1){

                // continuer plustard
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.close();
            }

        }catch (Exception e){
            System.err.println("Erreur lors de l'ajout du rapport");
            e.printStackTrace();
        }

    }
    @FXML
    public void annuler(ActionEvent event){
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}

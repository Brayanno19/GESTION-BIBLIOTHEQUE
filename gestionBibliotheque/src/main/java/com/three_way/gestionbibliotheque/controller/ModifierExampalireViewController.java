package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.ExemplaireServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Exemplaires;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ModifierExampalireViewController {

    @FXML private ComboBox<String> livreComboBox;
    @FXML private ComboBox<String> statutComboBox;
    @FXML private TextField isbnTextField;
    @FXML private TextField prevenanceTextField;

    private Exemplaires selectExamplaire;

    public void initDAta(Exemplaires exemplaires){

        selectExamplaire = exemplaires;

        livreComboBox.setValue(exemplaires.getTitreLivre());
        isbnTextField.setText(exemplaires.getIbsn());
        prevenanceTextField.setText(exemplaires.getPrevenance());
        statutComboBox.setValue(exemplaires.getStatut_exemplaire());
    }

    @FXML
    public  void upExamplaire(ActionEvent event){

        if(livreComboBox.getValue()==null){
            AlertHelper.afficheError("Nom de livre manquant","Veuillez selectionner le non d'un livre");
            return;
        }

        String nomL = livreComboBox.getValue();
        String isbn = isbnTextField.getText();
        String prov = prevenanceTextField.getText();
        String statut = statutComboBox.getValue();

        if (isbn.isEmpty() || prov.isEmpty())
        {
            AlertHelper.showWarning("Champs manquants","Veuillez remplir tous les champs");
            return;
        }
        ExemplaireServiceDAO exemplaireServiceDAO = new ExemplaireServiceDAO();

        if(exemplaireServiceDAO.modificationExamplaire(new Exemplaires(selectExamplaire.getExemplaire_id(),selectExamplaire.getId_livre(),isbn,statut,prov))){
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
            AlertHelper.AfficheInfo("Succès de la modification","Vous pourvez utilisez les nouveaux informations pour rechercher le livre");
        }else {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
            AlertHelper.afficheError("Erreur de Modification","Une erreur empeche la modification, verifier les champs et reésaiyez");
        }

    }

    @FXML
    public void onAnnuler(ActionEvent event)
    {
        Stage stage = (Stage) isbnTextField.getScene().getWindow();
        stage.close();
    }
}

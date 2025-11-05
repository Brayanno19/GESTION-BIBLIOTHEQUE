package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.ExemplaireServiceDAO;
import com.three_way.gestionbibliotheque.models.entiteService.GererLivreServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Exemplaires;
import com.three_way.gestionbibliotheque.models.entites.Livres;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class AjouterExamplaireViewController {
    @FXML private ComboBox<String> livreComboBox;
    @FXML private TextField isbnTextField;
    @FXML private ComboBox<String> statutComboBox;
    @FXML private TextField prevenanceTextField;

    private List<String> nameListe;

    @FXML
    public void initialize()
    {
        GererLivreServiceDAO livreServiceDAO = new GererLivreServiceDAO();
        nameListe = livreServiceDAO.getNameIdLivres();
        livreComboBox.getItems().addAll(nameListe);

        statutComboBox.getItems().addAll("Disponible","Non disponible");
        statutComboBox.setValue("Disponible");
    }

    @FXML
    public void newExample(ActionEvent event){
        int idLivre=0;

        try{
            if(livreComboBox.getValue() == null)
            {
                AlertHelper.showWarning("Non du livre manquant","Veuillez selectionnez un livre !");
                return;
            }
            else{
                String namLivreId = livreComboBox.getValue();
                String [] temp = namLivreId.split(" ");
                idLivre =  temp[0] == null ? Integer.parseInt(temp[0]): 1;
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        String codeISBN = isbnTextField.getText().trim();
        String statu = statutComboBox.getValue();
        String prevenance = prevenanceTextField.getText();

        if(codeISBN.isEmpty() || statu.isEmpty() || prevenance.isEmpty()){
            AlertHelper.showWarning("Champs manquants","Veuillez remplir tout les champs");
            return;
        }

        try{
            ExemplaireServiceDAO exemplaireServiceDAO = new ExemplaireServiceDAO();
            if(exemplaireServiceDAO.ajouterExamplaire(new Exemplaires(idLivre,codeISBN,statu,prevenance)))
            {
                GererLivreServiceDAO gererLivreServiceDAO = new GererLivreServiceDAO();
                gererLivreServiceDAO.incrementationNombreExemplaire(idLivre);
                AlertHelper.AfficheInfo("Nouveau examplaire ","Nouveau examplaire ajouter avec succès");
            }
            else{
                AlertHelper.afficheError("Echec de l'ajout de l'examplaire","Une erreur à causer l'echec de l'opération, verifiez les champs et reésaiyer");
                return;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
     @FXML
    public void onAnnuler(ActionEvent event){
         Stage stage = (Stage) isbnTextField.getScene().getWindow();
         stage.close();
    }
}

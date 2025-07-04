package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.AuthentifcationDAO;
import com.three_way.gestionbibliotheque.models.entites.Bibliothecaire;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import com.three_way.gestionbibliotheque.utils.NavigationHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.HashMap;
import java.util.Map;

public class RegisterViewController {
    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField emailField;
    @FXML private ComboBox<String> paysComboBox;
    @FXML private TextField telephoneField;
    @FXML private TextField villeField;
    @FXML private ComboBox<String> posteComboBox;
    @FXML private DatePicker dateNaissancePiker;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    private Map<String,String> indicatifsPays = new HashMap<>();

    @FXML
    protected void initialize()
    {
        remplirListePays();
        remplirPoste();

        // réagir au changement pour mettre l'indicatif
        paysComboBox.setOnAction(event -> {
            String selectPays = paysComboBox.getValue();
            if(selectPays !=null && indicatifsPays.containsKey(selectPays))
            {
                telephoneField.setText(indicatifsPays.get(selectPays)+ " ");
            }
        });
    }

    private void remplirListePays()
    {
        paysComboBox.getItems().addAll("Cameroun","Tchad","Gabon","Congo","Centrafrique");

        // remplir les indicatifs des pays
        indicatifsPays.put("Cameroun","+237");
        indicatifsPays.put("Tchad","+235");
        indicatifsPays.put("Gabon", "+241");
        indicatifsPays.put("Congo", "+242");
        indicatifsPays.put("Centrafrique", "+236");

        // valeur par defaut
        paysComboBox.setValue("Cameroun");
        telephoneField.setText(indicatifsPays.get("Cameroun")+ " ");
    }

    private void remplirPoste()
    {
        posteComboBox.getItems().addAll("Etudiant","Directeur","Enseignant","Chef niveau I","Chef niveau II","Chef niveau III");

        posteComboBox.setValue("Chef niveau I");
    }

    @FXML
    public void fonctionInscription(ActionEvent event)
    {
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String email = emailField.getText().trim();
        String pays = paysComboBox.getValue().trim() != null ? paysComboBox.getValue().trim() : "";
        String phone = telephoneField.getText().trim();
        String ville = villeField.getText().trim();
        String poste = posteComboBox.getValue().trim() != null ? posteComboBox.getValue().trim() : "";
        String date_naissance = dateNaissancePiker.getValue() != null ? dateNaissancePiker.getValue().toString() : "";
        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        AuthentifcationDAO authen = new AuthentifcationDAO();

        if(nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty())
        {
            AlertHelper.afficheError("Champ incomplet","Veillez remplir tous les champs qui ont l'étoile (*)");
            return;
        }

        if (!password.equals(confirmPassword))
        {
            AlertHelper.afficheError("Mot de passe incorrect","Veillez saisir les mots de passes identique");
            return;
        }

        if (password.length()<6)
        {
            AlertHelper.showWarning("Mot de passe faible","Veillez saisir un mot de passe solide pour plus de sécurité");
        }

        if(AlertHelper.showConfirmation("Confirmation","Confirmer-vous ces information pour votre compte ?"))
        {
            if (authen.registerBibliothecaire(new Bibliothecaire(nom,prenom,password,email,phone,date_naissance,pays,ville,poste)))
            {
                AlertHelper.AfficheInfo("Inscription réussir","Vous pourvez vous connecter maintenant");
                NavigationHelper.changerPage((Node) event.getSource(),"/com/three_way/gestionbibliotheque/login-view.fxml","Connexion");
            }
            else {
                AlertHelper.afficheError("Erreur D'inscription","Echec de lors de la création du compte");
            }
        }
        else {
            return;
        }

    }

    @FXML
    public void gotoLogin(ActionEvent event)
    {
        NavigationHelper.changerPage((Node) event.getSource(),"/com/three_way/gestionbibliotheque/login-view.fxml","Connection");
    }
}

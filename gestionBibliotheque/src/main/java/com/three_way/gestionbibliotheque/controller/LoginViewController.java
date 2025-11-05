package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.AuthentifcationDAO;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import com.three_way.gestionbibliotheque.utils.NavigationHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginViewController {
    @FXML private TextField textFieldName;
    @FXML private TextField passwordVisibleField;
    @FXML private PasswordField passwordField;
    @FXML private Button actionPasswordVisibilityButton;

    private boolean passwordVisible = false;

    @FXML
    private void initialize() {
        // Synchronise les deux champs à chaque modification
        passwordVisibleField.textProperty().bindBidirectional(passwordField.textProperty());
        gestionToucheEntre(textFieldName);
        gestionToucheEntre(passwordVisibleField);

        passwordField.setOnKeyPressed(keyEvent -> {
            if(keyEvent.getCode().toString().equals("ENTER")){
                fonctionLogin(new ActionEvent(passwordField,null));
            }
        });

    }
    private void gestionToucheEntre(TextField textFieldName)
    {
        textFieldName.setOnKeyPressed(keyEvent -> {
            if(keyEvent.getCode().toString().equals("ENTER"))
            {
                fonctionLogin(new ActionEvent(textFieldName,null));
            }
        });
    }
    public void actionPasswordVisibility(ActionEvent event)
    {
        passwordVisible = !passwordVisible;

        passwordVisibleField.setVisible(passwordVisible); // rendre visible le mot de passe
        passwordVisibleField.setManaged(passwordVisible);
        passwordField.setVisible(!passwordVisible); //rendre invisible le mot de passe
        passwordField.setManaged(!passwordVisible);

        actionPasswordVisibilityButton.setText(passwordVisible ? "🙈" : "👁"); // changer l'apparence du bouton en fonction de l'etat des champs
    }

    @FXML
    public void fonctionLogin(ActionEvent event)
    {
        AuthentifcationDAO authen = new AuthentifcationDAO();

        String nameOrEmail = textFieldName.getText().trim();
        String password = passwordField.isVisible() ? passwordField.getText().trim() : passwordVisibleField.getText().trim();

        if (nameOrEmail.isEmpty() || password.isEmpty()) {
            AlertHelper.showWarning("Champs manquants", "Veuillez remplir tous les champs");
            return;
        }

        int idUser = authen.loginBibliothecaire(nameOrEmail, password);

        if (idUser != -1) {
            AlertHelper.AfficheInfo("Connexion réussie", "Bienvenue " + nameOrEmail.toUpperCase());
            NavigationHelper.changerPage((Node) event.getSource(), "/com/three_way/gestionbibliotheque/dashboard-view.fxml", "Accueil");
        } else {
            AlertHelper.afficheError("Echec de la connexion", "Nom/email ou mot de passe incorrect");
        }
    }

    @FXML
    public void gotoRegister(ActionEvent event) {
        NavigationHelper.changerPage((Node) event.getSource(), "/com/three_way/gestionbibliotheque/register-view.fxml", "Créer un compte");
    }
}

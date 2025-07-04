package com.three_way.gestionbibliotheque;

import com.three_way.gestionbibliotheque.utils.NavigationHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;

public class BibliothequeController {

    @FXML
    protected void handleLoginButton(ActionEvent event) {
        NavigationHelper.changerPage((Node) event.getSource(),"/com/three_way/gestionbibliotheque/login-view.fxml","Connexion");
    }

    @FXML
    protected void handleRegisterButton(ActionEvent event){
        NavigationHelper.changerPage((Node) event.getSource(),"/com/three_way/gestionbibliotheque/register-view.fxml","Créer un Compte");
    }

    @FXML
    protected void handleInfoLink(){

    }
}
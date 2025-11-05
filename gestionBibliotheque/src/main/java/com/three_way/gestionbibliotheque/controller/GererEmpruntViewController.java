package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entites.Emprunt;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class GererEmpruntViewController {

    @FXML private TextField searchText;
    @FXML private TableView<Emprunt> empruntTable;
    @FXML private TableColumn<Emprunt, Integer> colId;
    @FXML private TableColumn<Emprunt, String> colMembre;
    @FXML private TableColumn<Emprunt, String> colLivre;
    @FXML private TableColumn<Emprunt, LocalDate> colDateEmprunt;
    @FXML private TableColumn<Emprunt, LocalDate> colDateRetourPrevu;
    @FXML private TableColumn<Emprunt, LocalDate> colDateRetourEffectif;
    @FXML private TableColumn<Emprunt, String> colStatut;
    @FXML private Label statusLabel;

    @FXML
    public void handleActualiser(ActionEvent actionEvent){

    }
    @FXML
    public void handleAjouter(ActionEvent actionEvent){

    }
    @FXML
    public void handleValiderRetour(ActionEvent actionEvent){

    }
    @FXML
    public void handleAnnuler(ActionEvent actionEvent){

    }
}

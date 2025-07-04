package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Categories;
import com.three_way.gestionbibliotheque.models.entites.Livres;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class GererCategorieController {


    @FXML private TableView<Categories> categorieTable;
    @FXML private TableColumn<Categories, Integer> colId;
    @FXML private TableColumn<Categories, String> colNom;
    @FXML private TableColumn<Categories, String> colDescription;
    @FXML private TableColumn<Categories, Integer> colNombreLivres;
    @FXML private Label selectionLabel;

    private ObservableList<Categories> listeCategories = FXCollections.observableArrayList();

    @FXML
    public void initialize()
    {
        //initialisation des colonnes
        colId.setCellValueFactory(new PropertyValueFactory<>("categorieId"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom_categorie"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description_categorie"));
        colNombreLivres.setCellValueFactory(new PropertyValueFactory<>("nombre_livres"));

        // charger le TableView

        CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
        List<Categories> categoriesList = categorieServiceDAO.getAllCategories();
        listeCategories = FXCollections.observableArrayList(categoriesList);

        categorieTable.setItems(listeCategories);

        // gestion des cliques
        categorieTable.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Categories>() {
            @Override
            public void changed(ObservableValue<? extends Categories> observableValue, Categories categories, Categories C1) {
                if (C1 != null)
                {
                    selectionLabel.setText("Livre selectionner:"+ C1.getNom_categorie());
                }
                else {
                    selectionLabel.setText("Aucun livre selectionner.");
                }
            }
        });

    }
    @FXML public void onAjouterCategorie()
    {

    }

    @FXML public void onModifierCategorie()
    {

    }

    @FXML public void onSupprimerCategorie()
    {

    }
}

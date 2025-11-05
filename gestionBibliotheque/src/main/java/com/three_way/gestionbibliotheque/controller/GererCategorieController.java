package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Categories;
import com.three_way.gestionbibliotheque.models.entites.Livres;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class GererCategorieController {


    @FXML private TableView<Categories> categorieTable;
    @FXML private TableColumn<Categories, Integer> colId;
    @FXML private TableColumn<Categories, String> colNom;
    @FXML private TableColumn<Categories, String> colDescription;
    @FXML private TableColumn<Categories, Integer> colNombreLivres;
    @FXML private Label selectionLabel;

    private ObservableList<Categories> listeCategories = FXCollections.observableArrayList();
    CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();

    @FXML
    public void initialize()
    {
        //initialisation des colonnes
        colId.setCellValueFactory(new PropertyValueFactory<>("categorieId"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom_categorie"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description_categorie"));
        colNombreLivres.setCellValueFactory(new PropertyValueFactory<>("nombre_livre"));

        // charger le TableView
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

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/ajouter-categorie-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setTitle("Ajouter une categorie");

            AjouterCategorieViewController categorieAjoute = loader.getController();
            categorieAjoute.setChangeObervableListe(listeCategories); // passer la liste en reference

            stage.setResizable(false);
            stage.setAlwaysOnTop(false);
            stage.setScene(scene);
            stage.show();
        }catch (Exception e){
            System.err.println("Erreur lors du chagement de la page ajouter-categorie-view.fxml");
            e.printStackTrace();
        }
    }

    @FXML public void onModifierCategorie()
    {
        Categories categories = categorieTable.getSelectionModel().getSelectedItem();
        if (categories != null)
        {
            try
            {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/modifier-categorie-view.fxml"));
                Parent root = loader.load();

                ModifierCategorieViewController motifierController = loader.getController();
                motifierController.initialise(categories);

                Stage stage = new Stage();
                stage.setTitle("Modifier une categorie");
                stage.setScene(new Scene(root));
                stage.setAlwaysOnTop(false);
                stage.setResizable(false);
                stage.show();
            }catch (Exception e){
                System.err.println("Erreur lors du chargement du fichier modifier-categorie-view.fxml");
                return;
            }
        }
        else {
            AlertHelper.showWarning("Aucun element selectionner","Veuillez selectionner un élément");
        }

    }

    @FXML public void onSupprimerCategorie()
    {
        List<Categories> categoriesList = categorieTable.getSelectionModel().getSelectedItems(); // recupration des elements selectionner
        List<Integer> listId = new ArrayList<>();
        if(categoriesList ==null || categoriesList.isEmpty())
        {
            AlertHelper.showWarning("Aucun element selectionner","Veuiller selectionner au moins un element");
            return;
        }

        for (Categories categories : categoriesList)
        {
            if(categories.getNombre_livre() == 0)
            {
                listId.add(categories.getCategorieId());
            }
        }

        if (listId.isEmpty())
        {
            AlertHelper.showWarning("Aucune categorie à supprimer", "Toutes les categories sélectionnées ont des livres disponibles.");
            return;
        }

        if (AlertHelper.showConfirmation("Suppresion de la categorie","Voulez-vous vraiment supprimer la selection ?"))
        {

            if(categorieServiceDAO.supprimerListe(listId))
            {
                List<Categories> categoriesListss = new ArrayList<>();
                for(Categories categories : categoriesList){
                    if (listId.contains(categories.getCategorieId())){
                        categoriesListss.add(categories);
                    }
                }
                listeCategories.removeAll(categoriesListss); // mettre à jour le tableView
                AlertHelper.AfficheInfo("Suppression","Suppression effectuer avec succe");
            }
            else {
                AlertHelper.afficheError("Echec de l'operation","Une erreur empeche la connexion à la base de donné");
            }
        }

    }
}

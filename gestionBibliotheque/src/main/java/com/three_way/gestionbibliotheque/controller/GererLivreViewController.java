package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entiteService.GererLivreServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Livres;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class GererLivreViewController {

    @FXML private TableView<Livres> livresTable;
    @FXML
    private TableColumn<Livres, Integer> idColumn;
    @FXML
    private TableColumn<Livres, String> titreColumn;
    @FXML
    private TableColumn<Livres, String> auteurColumn;
    @FXML
    private TableColumn<Livres, Integer> anneeColumn;
    @FXML
    private TableColumn<Livres, String> exemplaireColumn;
    @FXML private Label selectionLabel;
    private ObservableList<Livres> livres = FXCollections.observableArrayList();

    @FXML
    public void initialize()
    {
        // Initialisation des colonnes
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        titreColumn.setCellValueFactory(new PropertyValueFactory<>("titre"));
        auteurColumn.setCellValueFactory(new PropertyValueFactory<>("auteurPrincipale"));
        anneeColumn.setCellValueFactory(new PropertyValueFactory<>("anneePublication"));
        exemplaireColumn.setCellValueFactory(new PropertyValueFactory<>("nombreExemplaire"));

        GererLivreServiceDAO gererLivreServiceDAO = new GererLivreServiceDAO();
        List<Livres> livresList = gererLivreServiceDAO.getAllLivre();// recuperation de tous les livres depuis la BD
        livres = FXCollections.observableArrayList(livresList); // conversion en un observableArrayList
        livresTable.setItems(livres); // chargement des elements dans le tableau

        // gestion des doubles-cliques
        livresTable.setRowFactory(livresTableView -> {
            TableRow<Livres> ligne = new TableRow<>();
            ligne.setOnMouseClicked(mouseEvent -> {
                if (mouseEvent.getClickCount()==2 && !ligne.isEmpty()){
                    Livres livres1 = ligne.getItem();
                    afficherDetailsLivre(livres1);// methode pour afficher les detailes
                }
            });
            return ligne;
        });

        // gestion des clique
        livresTable.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Livres>() {
            @Override
            public void changed(ObservableValue<? extends Livres> observableValue, Livres livres, Livres t1) {
               if (t1 != null)
               {
                   selectionLabel.setText("Livre selectionner:  "+ t1.getTitre());
               }
               else {
                   selectionLabel.setText("Aucun livre selectionner.");
               }
            }
        });
    }



    @FXML
    public void onAjouterLivre(ActionEvent event)
    {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/ajouter-livre-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();

            AjouterLivreViewController ajoutLivre = loader.getController();
            ajoutLivre.setObservableListes(livres); // recuperer la observableListe pour mettre à jour

            stage.setTitle("Ajouter un livre");
            stage.setResizable(false);
            stage.setAlwaysOnTop(false);
            stage.setScene(scene);
            stage.show();
        }catch (Exception e)
        {
            System.err.println("Erreur lors du cgargement des infos du livre");
            e.printStackTrace();
        }
    }
    @FXML
    public void onModifierLivre(ActionEvent event)
    {
        Livres livreSelectionner = livresTable.getSelectionModel().getSelectedItem();
        if (livreSelectionner !=null)
        {
            try
            {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/modifier-livre-view.fxml"));
                Parent root = loader.load();

                ModifierLivreViewController modifierLivreViewController = loader.getController();
                modifierLivreViewController.initData(livreSelectionner);

                Stage stage = new Stage();
                stage.setTitle("Modifier le livre");
                stage.setResizable(false);
                stage.setAlwaysOnTop(false);
                stage.setScene(new Scene(root));
                stage.show();

            }
            catch (Exception e)
            {
                System.err.println("Erreur lors du chargement de page de modification de livre");
                e.printStackTrace();
            }
        }
        else {
            AlertHelper.showWarning("Aucun element selectionner","Veuillez selectionné un élement");
            return;
        }
    }
    @FXML
    public void onSupprimerLivre(ActionEvent event)
    {
        //Livres livreSelectionner = livresTable.getSelectionModel().getSelectedItem();
        GererLivreServiceDAO serviceDAO = new GererLivreServiceDAO();
        /*if (livreSelectionner != null && livreSelectionner.getNombreExemplaire() ==0)
        {
            if(AlertHelper.showConfirmation("Suppression","Voulez-vous vraiment supprimer se livre ?"))
            {
                if (serviceDAO.supprimerLivre(livreSelectionner.getId()))
                {
                    AlertHelper.AfficheInfo("Success de la suppresion","Le livre à été supprimer de la bibliotheque");
                }
                else {
                    AlertHelper.afficheError("Echec de la suppresion","Une erreur empeche la suppresion du livre");
                }
            }
        }
        else {
            AlertHelper.showWarning("Aucun element selectionner","Veuillez selectionné un élement");
            return;
        }*/

        List<Livres> livresList = livresTable.getSelectionModel().getSelectedItems();
        List<Integer> integerList = new ArrayList<>();

        // Vérifiez si la liste des livres sélectionnés est vide
        if (livresList == null || livresList.isEmpty()) {
            AlertHelper.showWarning("Aucun élément sélectionné", "Veuillez sélectionner au moins un élément.");
            return;
        }

        // Parcourez la liste pour ajouter les IDs des livres dont le nombre d'exemplaires est egale à 0
        for (Livres livre : livresList) {
            if (livre.getNombreExemplaire() == 0) {
                integerList.add(livre.getId());
            }
        }

        // Vérifiez s'il y a des livres à supprimer
        if (integerList.isEmpty()) {
            AlertHelper.showWarning("Aucun livre à supprimer", "Tous les livres sélectionnés ont des exemplaires disponibles.");
            return;
        }

        // Demander confirmation avant de supprimer
        if (AlertHelper.showConfirmation("Suppression", "Voulez-vous vraiment supprimer les livres sélectionnés ?")) {
            if (serviceDAO.supprimerLivres(integerList)) {
                CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
                List<Livres> livreSupprimer = new ArrayList<>();
                for (Livres livre : livresList) {
                    if (integerList.contains(livre.getId()))
                    {
                        categorieServiceDAO.decrementNombreLivre(livre.getNomCategorie());
                        livreSupprimer.add(livre);
                    }
                }
                // mettre à jour le tableView
                livres.removeAll(livreSupprimer);
                AlertHelper.AfficheInfo("Succès de la suppression", "Les livres ont été supprimés de la bibliothèque.");
            } else {
                AlertHelper.afficheError("Échec de la suppression", "Une erreur empêche la suppression des livres.");
            }
        }
    }

    // methode pour charger la page d'information pour un livre
    private  void afficherDetailsLivre(Livres livres11)
    {
        try
        {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/info-livre.fxml"));

            Parent root = fxmlLoader.load();

            InfoLivreController infoLivreController = fxmlLoader.getController();
            infoLivreController.initialisation(livres11);

            Stage stage = new Stage();
            stage.setAlwaysOnTop(false);// mettre toujours la page en prmier plan
            stage.setResizable(false); // refuser le redimensionnement
            stage.setScene(new Scene(root));
            stage.show();
        }catch (Exception e)
        {
            System.err.println("Erreur lors du cgargement des infos du livre");
            e.printStackTrace();
        }
    }
}

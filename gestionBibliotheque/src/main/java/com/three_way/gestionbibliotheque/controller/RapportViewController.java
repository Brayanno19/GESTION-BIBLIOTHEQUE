package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.GererLivreServiceDAO;
import com.three_way.gestionbibliotheque.models.entiteService.GererRapportServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Rapport;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class RapportViewController {

    @FXML private TableView<Rapport> rapportTable;
    @FXML private TableColumn<Rapport, Integer> colId;
    @FXML private TableColumn<Rapport, String> colNiveau;
    @FXML private TableColumn<Rapport, String> colTitre;
    @FXML private TableColumn<Rapport, String> colAuteur;
    @FXML private TableColumn<Rapport, String> colDate;
    @FXML private TableColumn<Rapport, String> colModule;
    @FXML private TableColumn<Rapport, String> colNote;

    @FXML private ComboBox<String> niveauComboBox;
    @FXML private TextField searchField;

    private ObservableList listeRapportObservable;

    public void initialize(){
        // initialisation des colonnes
        colId.setCellValueFactory(new PropertyValueFactory<>("rapportId"));
        colNiveau.setCellValueFactory( new PropertyValueFactory<>("niveau"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colAuteur.setCellValueFactory(new PropertyValueFactory<>("auteur"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateSoumission"));
        colModule.setCellValueFactory(new PropertyValueFactory<>("module"));
        colNote.setCellValueFactory(new PropertyValueFactory<>("noteRapport"));


        GererRapportServiceDAO rapportService = new GererRapportServiceDAO();
        List<Rapport> rapportList = rapportService.getAllRapport();

        listeRapportObservable = FXCollections.observableList(rapportList);

        rapportTable.setItems(listeRapportObservable);

        niveauComboBox.getItems().addAll("L-I","L-II","L-III");
        niveauComboBox.setValue("L-II");

    }
    @FXML
    public void handleNiveauChange(ActionEvent event){
        String niveau = niveauComboBox.getValue();
        GererRapportServiceDAO gererRapport = new GererRapportServiceDAO();
        try{
            if (niveau.isEmpty()){
                rapportTable.setItems(listeRapportObservable);
            }

            if (niveau.equals("L-I")){
                List<Rapport> tempListe = gererRapport.getAllRapportL1();
                listeRapportObservable.setAll(FXCollections.observableList(tempListe));
            } else if (niveau.equals("L-II")) {
                List<Rapport> tempListe = gererRapport.getAllRapportL2();
                listeRapportObservable.setAll(FXCollections.observableList(tempListe));
            }else {
                List<Rapport> tempListe = gererRapport.getAllRapportL3();
                listeRapportObservable.setAll(FXCollections.observableList(tempListe));
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleAjouter(ActionEvent event){

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/ajouter-rapport-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();

            AjouterRapportViewController ajoutRapport = loader.getController();
            ajoutRapport.setTempListeObservable(listeRapportObservable);// recuperer la observableListe pour mettre à jour

            stage.setTitle("Ajouter un rapport");
            stage.setResizable(false);
            stage.setAlwaysOnTop(false);
            stage.setScene(scene);
            stage.show();
        }catch (Exception e)
        {
            System.err.println("Erreur lors du chargement des infos du rapport");
            e.printStackTrace();
        }
    }

    @FXML
    public void handleSupprimer(ActionEvent event){
        List<Rapport> deleteListe = rapportTable.getSelectionModel().getSelectedItems();
        List<Integer> deleteListeId = new ArrayList<>();
        if (deleteListe.isEmpty() || deleteListe == null){
            AlertHelper.showWarning("Aucun élément selectionné","Veuillez selectionné au moins un éléments");
            return;
        }

        for(Rapport rap : deleteListe){
            deleteListeId.add(rap.getRapportId());
        }

        GererRapportServiceDAO rapService = new GererRapportServiceDAO();
        if(rapService.deleteRapports(deleteListeId)){
            listeRapportObservable.removeAll(deleteListe);
            AlertHelper.AfficheInfo("Rapport supprimé","Les rapports supprimés définitivement ");
        }else {
            AlertHelper.afficheError("Erreur de suppression","Une erreur est survenu lors de la suppression");
        }


    }

    @FXML
    public void handleExporterPDF(ActionEvent event){

    }
}

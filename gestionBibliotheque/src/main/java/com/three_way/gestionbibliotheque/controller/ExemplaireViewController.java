package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entiteService.ExemplaireServiceDAO;
import com.three_way.gestionbibliotheque.models.entiteService.GererLivreServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Exemplaires;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.ScheduledService;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ExemplaireViewController {

    @FXML
    private TableView<Exemplaires> exemplaireTable;

    @FXML
    private TableColumn<Exemplaires, Integer> colId;
    @FXML
    private TableColumn<Exemplaires, String> colTitreLivre;

    @FXML
    private TableColumn<Exemplaires, String> colISBN;

    @FXML
    private TableColumn<Exemplaires, String> colStatut;

    @FXML
    private TableColumn<Exemplaires, String> colProvenance;

    @FXML
    private TextField searchField;

    @FXML
    Label selectionLabeld;

    private ObservableList<Exemplaires> exemplaireList = FXCollections.observableArrayList();

    private Task<List<Exemplaires>> taskDerechercher;
    private final ScheduledExecutorService scheduledService = Executors.newSingleThreadScheduledExecutor();
    private ScheduledFuture<?> scheduledFuture;


    @FXML
    public void initialize()
    {
        colId.setCellValueFactory(new PropertyValueFactory<>("exemplaire_id"));
        colTitreLivre.setCellValueFactory(cellData -> cellData.getValue().titreLivreProperty());
        colISBN.setCellValueFactory(new PropertyValueFactory<>("ibsn"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut_exemplaire"));
        colProvenance.setCellValueFactory(new PropertyValueFactory<>("prevenance"));

        ExemplaireServiceDAO exemplaireServiceDAO = new ExemplaireServiceDAO();
        List<Exemplaires> listExemplaire = exemplaireServiceDAO.getAllExemplaire();

        ajouterTitreLiVres(listExemplaire);

        exemplaireList = FXCollections.observableList(listExemplaire);
        exemplaireTable.setItems(exemplaireList); // chargement complete du tableView

        // un changeListinner permet d'écouter le champ de saisir pour la reherche
        searchField.textProperty().addListener(((observableValue, s, t1) -> {
            if (scheduledFuture != null && !scheduledFuture.isDone()){
                scheduledFuture.cancel(false); // annule la tache precedente
            }

            scheduledFuture = scheduledService.schedule(()->{
                if (t1.trim().isEmpty() || t1 == null){
                    Platform.runLater(()-> exemplaireTable.setItems(exemplaireList)); //recharger le liste complete dans le thread javaFX
                }else {
                    rechercher(t1.trim());
                }

            },300, TimeUnit.MILLISECONDS); // effectuer les requete après 3 secondes

        }));

        selectionLabeld.setVisible(false);
    }
    // fonction utilitaire

    private void ajouterTitreLiVres(List<Exemplaires> listExemplaires)
    {
        List<Integer> listeId = new ArrayList<>();
        GererLivreServiceDAO gererLivreServiceDAO = new GererLivreServiceDAO();

        for (Exemplaires exem : listExemplaires){
            listeId.add(exem.getId_livre());
        }

        List<String> nomListe = gererLivreServiceDAO.getNameLivres(listeId);

        for (int i=0;i<listExemplaires.size();i++){
            listExemplaires.get(i).setTitreLivre(nomListe.get(i));
        }
    }
    @FXML
    public void onAjouterExemplaire(ActionEvent event)
    {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/ajouter-examplaire-view.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = new Stage();
            stage.setResizable(true);
            stage.setMinWidth(600);
            stage.setMinHeight(600);
            stage.setScene(new Scene(root));
            stage.show();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    public void onModifierExemplaire(ActionEvent event)
    {
        Exemplaires exemplaires = exemplaireTable.getSelectionModel().getSelectedItem();
        if (exemplaires !=null){
            try
            {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/three_way/gestionbibliotheque/modifier-examplaire.fxml"));
                Parent root = fxmlLoader.load();

                ModifierExampalireViewController modifierController = fxmlLoader.getController();
                modifierController.initDAta(exemplaires);
                Stage stage = new Stage();
                stage.setResizable(true);
                stage.setMinHeight(600);
                stage.setMinWidth(600);
                stage.setScene(new Scene(root));
                stage.show();
            }catch (Exception e){
                e.printStackTrace();
                System.err.println("Erreur de cgargement de la page de modification de l'exemplaire");
            }
        }else {
            AlertHelper.showWarning("Aucun element selectionner","Veuillez selectionné un élement");
        }

    }

    @FXML
    public void onSupprimerExemplaire(ActionEvent event)
    {
        List<Exemplaires> selectExamplaires = exemplaireTable.getSelectionModel().getSelectedItems();
        ExemplaireServiceDAO exemplaireServiceDAO = new ExemplaireServiceDAO();

        if (selectExamplaires == null || selectExamplaires.isEmpty())
        {
            AlertHelper.showWarning("Aucun élément sélectionné", "Veuillez sélectionner au moins un élément.");
            return;
        }


        List<Integer> list = new ArrayList<>();

        for (Exemplaires exemplaires : selectExamplaires){
            list.add(exemplaires.getExemplaire_id());
        }


        if (AlertHelper.showConfirmation("Suppression", "Voulez-vous vraiment supprimer les livres sélectionnés ?")){
            if (exemplaireServiceDAO.deleteExamplaire(list))
            {
                GererLivreServiceDAO gererLivreServiceDAO = new GererLivreServiceDAO();
                for(Exemplaires exam : selectExamplaires)
                {
                    gererLivreServiceDAO.decrementNombreExemplaire(exam.getId_livre());
                }
                AlertHelper.AfficheInfo("Suppresion Examplaire","Examplaire supprimer avec succes");
            }else {
                AlertHelper.afficheError("Erreur de suppression","Une erreur à cuaser l'echec de la suppression des élément(s)");
                return;
            }
        }else {
            return;
        }
    }

    @FXML
    public  void onRechercher(ActionEvent event)
    {
        String stringText = searchField.getText();

        if (stringText.isEmpty() || stringText == null) Platform.runLater(()-> exemplaireTable.setItems(exemplaireList));

        rechercher(stringText);
    }

    public List<Exemplaires> getExemplaireWithInfo(String infoExemplaire){
        ExemplaireServiceDAO DaoExemplaire = new ExemplaireServiceDAO();

        return DaoExemplaire.getExemplaireInfo(infoExemplaire);
    }

    public void rechercher(String text){

        if (taskDerechercher != null && taskDerechercher.isRunning()){ // verifie si une rechercher est encore
            taskDerechercher.cancel(); // annule les ansciennes operations
        }

        taskDerechercher = new Task<>() {
            @Override
            protected List<Exemplaires> call() throws Exception {
                return getExemplaireWithInfo(text);
            }

            @Override
            protected void succeeded() {
                super.succeeded();

                List<Exemplaires> exemListe = getValue(); // recupere le resultat effectuer dans le thread de recherche
                ajouterTitreLiVres(exemListe); // ajouter les titres des livres
                Platform.runLater(()->exemplaireTable.getItems().setAll(exemListe)); // passer la nouvelle liste au tableView
            }

            @Override
            protected void failed() {
                super.failed();
                Platform.runLater(() ->selectionLabeld.setVisible(true));
            }
        };

        new Thread(taskDerechercher).start(); // executé dans un thread different
    }

    public void stopRechercheService(){
        if (scheduledService != null || !scheduledService.isShutdown()){
            scheduledService.shutdownNow();
        }
    }
}

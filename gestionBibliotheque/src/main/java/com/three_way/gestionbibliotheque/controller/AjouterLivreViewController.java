package com.three_way.gestionbibliotheque.controller;

import com.three_way.gestionbibliotheque.models.entiteService.CategorieServiceDAO;
import com.three_way.gestionbibliotheque.models.entiteService.GererLivreServiceDAO;
import com.three_way.gestionbibliotheque.models.entites.Livres;
import com.three_way.gestionbibliotheque.utils.AlertHelper;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import static com.sun.org.apache.xalan.internal.xsltc.compiler.util.Type.Node;

public class AjouterLivreViewController {
    @FXML private TextField titreField;
    @FXML private TextField sousTitreField;
    @FXML private TextField auteurField;
    @FXML private TextField anneeField;
    @FXML private TextField editeurField;
    @FXML private TextField langueField;
    @FXML private TextField nombrePageField;
    @FXML private TextArea resumeField;
    @FXML private ComboBox<String> categorieComboBox;
    @FXML private TextField nombreExemplaireField;

    private ObservableList<Livres> referenceListe;

    @FXML
    public void initialize() {
        CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
        categorieComboBox.getItems().addAll(categorieServiceDAO.getAllNameCategorie());
        nombreExemplaireField.setText("0");
    }

    public void setObservableListes(ObservableList<Livres> referenceListe)
    {
        this.referenceListe = referenceListe;
    }

    @FXML
    public void ajouterLivre(ActionEvent event)
    {
        try
        {
            if ( titreField.getText().isEmpty() || sousTitreField.getText().isEmpty() || auteurField.getText().isEmpty() || anneeField.getText().isEmpty() || editeurField.getText().isEmpty()
            || langueField.getText().isEmpty() || resumeField.getText().isEmpty())
            {
                AlertHelper.afficheError("Champ vide","Veuillez remplir tous les champs");
                return;
            }

            GererLivreServiceDAO gererLivreServiceDAO = new GererLivreServiceDAO();
            Livres livres = new Livres(
                    titreField.getText(),
                    sousTitreField.getText(),
                    auteurField.getText(),
                    anneeField.getText(),
                    editeurField.getText(),
                    langueField.getText(),
                    Integer.parseInt(nombrePageField.getText()),
                    categorieComboBox.getValue(),
                    resumeField.getText(),
                    0
            );

            int livreId = gererLivreServiceDAO.ajouterLivre(livres);

            if (livreId != -1)
            {
                CategorieServiceDAO categorieServiceDAO = new CategorieServiceDAO();
                categorieServiceDAO.incrementNombreLivre(livres.getNomCategorie());

                livres.setId(livreId);
                referenceListe.add(livres);

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.close();

                AlertHelper.AfficheInfo("Nouveau livre","Livre ajouter avec success");
            }
            else {
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.close();
                AlertHelper.afficheError("Echec de l'ajout","Une erreur est survenu lors de l'opération");
                return;
            }
        }catch (Exception e)
        {
            System.err.println("Erreur lors de l'ajout du livre");
            e.printStackTrace();
        }
    }

    @FXML
    public  void annuler()
    {
        Stage stage = (Stage) titreField.getScene().getWindow();
        stage.close();
    }
}

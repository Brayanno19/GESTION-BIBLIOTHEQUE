package com.three_way.gestionbibliotheque.models.entites;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Exemplaires {
    private int exemplaire_id;
    private int id_livre;
    private String ibsn;
    private String statut_exemplaire;
    private String prevenance;

    private SimpleStringProperty titreLivre;

    public StringProperty titreLivreProperty() {
        return titreLivre;
    }

    public void setTitreLivre(String titre) {  this.titreLivre.set(titre);}

    public String getTitreLivre() {
        return titreLivre.get();
    }

    public int getExemplaire_id() {
        return exemplaire_id;
    }

    public void setExemplaire_id(int exemplaire_id) {
        this.exemplaire_id = exemplaire_id;
    }

    public int getId_livre() {
        return id_livre;
    }

    public void setId_livre(int id_livre) {
        this.id_livre = id_livre;
    }

    public String getIbsn() {
        return ibsn;
    }

    public void setIbsn(String ibsn) {
        this.ibsn = ibsn;
    }

    public String getStatut_exemplaire() {
        return statut_exemplaire;
    }

    public void setStatut_exemplaire(String statut_exemplaire) {
        this.statut_exemplaire = statut_exemplaire;
    }

    public String getPrevenance() {
        return prevenance;
    }

    public void setPrevenance(String prevenance) {
        this.prevenance = prevenance;
    }



    public Exemplaires(int exemplaire_id, int id_livre, String ibsn, String statut_exemplaire, String prevenance, String titreLivre) {
        this.exemplaire_id = exemplaire_id;
        this.id_livre = id_livre;
        this.ibsn = ibsn;
        this.statut_exemplaire = statut_exemplaire;
        this.prevenance = prevenance;
        this.titreLivre = new SimpleStringProperty(titreLivre);
    }

    public Exemplaires(String prevenance, String statut_exemplaire, String ibsn, int id_livre, String titreLivre) {
        this.prevenance = prevenance;
        this.statut_exemplaire = statut_exemplaire;
        this.ibsn = ibsn;
        this.id_livre = id_livre;
        this.titreLivre = new SimpleStringProperty(titreLivre);
    }

    public Exemplaires(int id_livre, String ibsn, String statut_exemplaire, String prevenance, String titreLivre) {
        this.id_livre = id_livre;
        this.ibsn = ibsn;
        this.statut_exemplaire = statut_exemplaire;
        this.prevenance = prevenance;
        this.titreLivre = new SimpleStringProperty(titreLivre);
    }

    public Exemplaires(int id_livre, String ibsn, String statut_exemplaire, String prevenance) {
        this.id_livre = id_livre;
        this.ibsn = ibsn;
        this.statut_exemplaire = statut_exemplaire;
        this.prevenance = prevenance;
        this.titreLivre = new SimpleStringProperty("");
    }

    public Exemplaires(int exemplaire_id, int id_livre, String ibsn, String statut_exemplaire, String prevenance) {
        this.exemplaire_id = exemplaire_id;
        this.id_livre = id_livre;
        this.ibsn = ibsn;
        this.statut_exemplaire = statut_exemplaire;
        this.prevenance = prevenance;
        this.titreLivre = new SimpleStringProperty("");
    }
}

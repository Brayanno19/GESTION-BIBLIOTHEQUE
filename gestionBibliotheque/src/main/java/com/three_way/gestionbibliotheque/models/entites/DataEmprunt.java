package com.three_way.gestionbibliotheque.models.entites;

public class DataEmprunt {
    private int id_emprunt;
    private String userName;
    private String titreLivre;
    private String dateEmprunt;
    private String dateRetour;
    private String dateRetourEffectif;
    private String statut;
    private String bibliothecaireRetourName;
    private String bibliothecaireEmpruntName;

    public int getId_emprunt() {
        return id_emprunt;
    }

    public void setId_emprunt(int id_emprunt) {
        this.id_emprunt = id_emprunt;
    }

    public String getBibliothecaireEmpruntName() {
        return bibliothecaireEmpruntName;
    }

    public void setBibliothecaireEmpruntName(String bibliothecaireEmpruntName) {
        this.bibliothecaireEmpruntName = bibliothecaireEmpruntName;
    }

    public String getBibliothecaireRetourName() {
        return bibliothecaireRetourName;
    }

    public void setBibliothecaireRetourName(String bibliothecaireRetourName) {
        this.bibliothecaireRetourName = bibliothecaireRetourName;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getDateRetourEffectif() {
        return dateRetourEffectif;
    }

    public void setDateRetourEffectif(String dateRetourEffectif) {
        this.dateRetourEffectif = dateRetourEffectif;
    }

    public String getDateRetour() {
        return dateRetour;
    }

    public void setDateRetour(String dateRetour) {
        this.dateRetour = dateRetour;
    }

    public String getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(String dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public String getTitreLivre() {
        return titreLivre;
    }

    public void setTitreLivre(String titreLivre) {
        this.titreLivre = titreLivre;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public DataEmprunt(int id_emprunt, String userName, String titreLivre, String dateEmprunt, String dateRetour, String dateRetourEffectif, String statut, String bibliothecaireRetourName, String bibliothecaireEmpruntName) {
        this.id_emprunt = id_emprunt;
        this.userName = userName;
        this.titreLivre = titreLivre;
        this.dateEmprunt = dateEmprunt;
        this.dateRetour = dateRetour;
        this.dateRetourEffectif = dateRetourEffectif;
        this.statut = statut;
        this.bibliothecaireRetourName = bibliothecaireRetourName;
        this.bibliothecaireEmpruntName = bibliothecaireEmpruntName;
    }

    public DataEmprunt(){

    }
}

package com.three_way.gestionbibliotheque.models.entites;

public class Emprunt {
    private int emprunt_id;
    private String user_name ;
    private int id_exemplaire;
    private String date_emprunt;
    private String date_retour_prevue ;
    private String date_retour_reelle ;
    private int id_bibliothecaire_emprunt;
    private int id_bibliothecaire_retour;
    private boolean est_prolonge;
    private int nombre_prolongations;
    private float amende_encourue;
    private float amende_payee;
    private String date_paiement_amende;
    private String statut;
    public int getEmprunt_id() {
        return emprunt_id;
    }

    public void setEmprunt_id(int userName) {
        this.emprunt_id = userName;
    }

    public String getUserName() {
        return user_name;
    }

    public void setId_membre(String userName) {
        this.user_name = userName;
    }

    public int getId_exemplaire() {
        return id_exemplaire;
    }

    public void setId_exemplaire(int id_exemplaire) {
        this.id_exemplaire = id_exemplaire;
    }

    public String getDate_paiement_amende() {
        return date_paiement_amende;
    }

    public void setDate_paiement_amende(String date_paiement_amende) {
        this.date_paiement_amende = date_paiement_amende;
    }

    public float getAmende_encourue() {
        return amende_encourue;
    }

    public void setAmende_encourue(float amende_encourue) {
        this.amende_encourue = amende_encourue;
    }

    public float getAmende_payee() {
        return amende_payee;
    }

    public void setAmende_payee(float amende_payee) {
        this.amende_payee = amende_payee;
    }

    public int getNombre_prolongations() {
        return nombre_prolongations;
    }

    public void setNombre_prolongations(int nombre_prolongations) {
        this.nombre_prolongations = nombre_prolongations;
    }

    public boolean isEst_prolonge() {
        return est_prolonge;
    }

    public void setEst_prolonge(boolean est_prolonge) {
        this.est_prolonge = est_prolonge;
    }

    public int getId_bibliothecaire_retour() {
        return id_bibliothecaire_retour;
    }

    public void setId_bibliothecaire_retour(int id_bibliothecaire_retour) {
        this.id_bibliothecaire_retour = id_bibliothecaire_retour;
    }

    public int getId_bibliothecaire_emprunt() {
        return id_bibliothecaire_emprunt;
    }

    public void setId_bibliothecaire_emprunt(int id_bibliothecaire_emprunt) {
        this.id_bibliothecaire_emprunt = id_bibliothecaire_emprunt;
    }

    public String getDate_retour_reelle() {
        return date_retour_reelle;
    }

    public void setDate_retour_reelle(String date_retour_reelle) {
        this.date_retour_reelle = date_retour_reelle;
    }

    public String getDate_retour_prevue() {
        return date_retour_prevue;
    }

    public void setDate_retour_prevue(String date_retour_prevue) {
        this.date_retour_prevue = date_retour_prevue;
    }

    public String getDate_emprunt() {
        return date_emprunt;
    }

    public void setDate_emprunt(String date_emprunt) {
        this.date_emprunt = date_emprunt;
    }
    public String getStatut(){return statut;}
    public void setStatut(String statut){this.statut= statut;}

    public Emprunt(int emprunt_id, String userName, int id_exemplaire, String date_emprunt, String date_retour_prevue, String date_retour_reelle, int id_bibliothecaire_emprunt, int id_bibliothecaire_retour, boolean est_prolonge, int nombre_prolongations, float amende_encourue, float amende_payee, String date_paiement_amende,String statut) {
        this.emprunt_id = emprunt_id;
        this.user_name = userName;
        this.id_exemplaire = id_exemplaire;
        this.date_emprunt = date_emprunt;
        this.date_retour_prevue = date_retour_prevue;
        this.date_retour_reelle = date_retour_reelle;
        this.id_bibliothecaire_emprunt = id_bibliothecaire_emprunt;
        this.id_bibliothecaire_retour = id_bibliothecaire_retour;
        this.est_prolonge = est_prolonge;
        this.nombre_prolongations = nombre_prolongations;
        this.amende_encourue = amende_encourue;
        this.amende_payee = amende_payee;
        this.date_paiement_amende = date_paiement_amende;
        this.statut = statut;
    }

    public Emprunt(int emprunt_id, String userName, int id_exemplaire, String date_emprunt, String date_retour_prevue, int id_bibliothecaire_emprunt) {
        this.emprunt_id = emprunt_id;
        this.user_name = userName;
        this.id_exemplaire = id_exemplaire;
        this.date_emprunt = date_emprunt;
        this.date_retour_prevue = date_retour_prevue;
        this.id_bibliothecaire_emprunt = id_bibliothecaire_emprunt;
        this.statut = "en cour";
    }

    public  Emprunt(){

    }
}

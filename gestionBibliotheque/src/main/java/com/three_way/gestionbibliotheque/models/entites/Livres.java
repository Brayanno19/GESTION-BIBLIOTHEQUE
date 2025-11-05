package com.three_way.gestionbibliotheque.models.entites;

public class Livres {
    private int id;
    private String titre;
    private String sousTitre;
    private String auteurPrincipale;
    private String anneePublication;
    private String editeur;
    private String langue;
    private int nombrePage;
    private String resume;
    private String dateAjout;
    private String nomCategorie;
    private int nombreExemplaire;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getSousTitre() {
        return sousTitre;
    }

    public void setSousTitre(String sousTitre) {
        this.sousTitre = sousTitre;
    }

    public String getAuteurPrincipale() {
        return auteurPrincipale;
    }

    public void setAuteurPrincipale(String auteurPrincipale) {
        this.auteurPrincipale = auteurPrincipale;
    }

    public String getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(String anneePublication) {
        this.anneePublication = anneePublication;
    }

    public String getEditeur() {
        return editeur;
    }

    public void setEditeur(String editeur) {
        this.editeur = editeur;
    }

    public String getLangue() {
        return langue;
    }

    public void setLangue(String langue) {
        this.langue = langue;
    }

    public int getNombrePage() {
        return nombrePage;
    }

    public void setNombrePage(int nombrePage) {
        this.nombrePage = nombrePage;
    }

    public String getNomCategorie() {
        return nomCategorie;
    }

    public void setNomCategorie(String nomCategorie) {
        this.nomCategorie = nomCategorie;
    }

    public String getResume() {
        return resume;
    }

    public void setResume(String resume) {
        this.resume = resume;
    }

    public String getDateAjout() {
        return dateAjout;
    }

    public void setDateAjout(String dateAjout) {
        this.dateAjout = dateAjout;
    }

    public int getNombreExemplaire() {
        return nombreExemplaire;
    }

    public void setNombreExemplaire(int nombreExemplaire) {
        this.nombreExemplaire = nombreExemplaire;
    }

    public Livres(String titre, String sousTitre, String auteurPrincipale, String anneePublication, String editeur, String langue, int nombrePage,String nomCategorie, String resume,int nombreExemplaire) {
        this.titre = titre;
        this.sousTitre = sousTitre;
        this.auteurPrincipale = auteurPrincipale;
        this.anneePublication = anneePublication;
        this.editeur = editeur;
        this.langue = langue;
        this.nombrePage = nombrePage;
        this.nomCategorie = nomCategorie;
        this.resume = resume;
        this.nombreExemplaire = nombreExemplaire;
    }

    public Livres(int id, int nombreExemplaire, String dateAjout, String resume, int nombrePage, String langue, String editeur, String anneePublication, String auteurPrincipale, String sousTitre, String titre) {
        this.id = id;
        this.nombreExemplaire = nombreExemplaire;
        this.dateAjout = dateAjout;
        this.resume = resume;
        this.nombrePage = nombrePage;
        this.langue = langue;
        this.editeur = editeur;
        this.anneePublication = anneePublication;
        this.auteurPrincipale = auteurPrincipale;
        this.sousTitre = sousTitre;
        this.titre = titre;
    }
    public Livres(int id,String titre, String sousTitre, String auteurPrincipale, String anneePublication, String editeur, String langue, int nombrePage,String nomCategorie, String resume,int nombreExemplaire) {
        this.id=id;
        this.titre = titre;
        this.sousTitre = sousTitre;
        this.auteurPrincipale = auteurPrincipale;
        this.anneePublication = anneePublication;
        this.editeur = editeur;
        this.langue = langue;
        this.nombrePage = nombrePage;
        this.nomCategorie = nomCategorie;
        this.resume = resume;
        this.nombreExemplaire = nombreExemplaire;
    }

    public Livres(){}

}

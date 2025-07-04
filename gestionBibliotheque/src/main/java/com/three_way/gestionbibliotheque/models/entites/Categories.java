package com.three_way.gestionbibliotheque.models.entites;

public class Categories {
    private int categorieId;
    private String nom_categorie;
    private String description_categorie;
    private int nombre_livre;

    public int getCategorieId() {
        return categorieId;
    }

    public void setCategorieId(int categorieId) {
        this.categorieId = categorieId;
    }

    public String getNom_categorie() {
        return nom_categorie;
    }

    public void setNom_categorie(String nom_categorie) {
        this.nom_categorie = nom_categorie;
    }

    public int getNombre_livre() {
        return nombre_livre;
    }

    public void setNombre_livre(int nombre_livre) {
        this.nombre_livre = nombre_livre;
    }

    public String getDescription_categorie() {
        return description_categorie;
    }

    public void setDescription_categorie(String description_categorie) {
        this.description_categorie = description_categorie;
    }

    public Categories(String nom_categorie, String description_categorie, int nombre_livre) {
        this.nom_categorie = nom_categorie;
        this.description_categorie = description_categorie;
        this.nombre_livre = nombre_livre;
    }

    public Categories(int categorieId, String nom_categorie, String description_categorie, int nombre_livre) {
        this.categorieId = categorieId;
        this.nom_categorie = nom_categorie;
        this.description_categorie = description_categorie;
        this.nombre_livre = nombre_livre;
    }

    public Categories(String nom_categorie, String description_categorie) {
        this.nom_categorie = nom_categorie;
        this.description_categorie = description_categorie;
    }

    public Categories() {
    }
}

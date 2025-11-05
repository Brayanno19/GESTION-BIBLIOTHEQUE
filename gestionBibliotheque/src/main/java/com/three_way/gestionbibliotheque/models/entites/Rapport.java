package com.three_way.gestionbibliotheque.models.entites;

public class Rapport {

    private int rapportId;
    private String niveau;
    private String titre;
    private String auteur;
    private String module;
    private String dateSoumission;
    private float noteRapport;

    public int getRapportId() {
        return rapportId;
    }

    public void setRapportId(int rapportId) {
        this.rapportId = rapportId;
    }

    public float getNoteRapport() {
        return noteRapport;
    }

    public void setNoteRapport(float noteRapport) {
        this.noteRapport = noteRapport;
    }

    public String getDateSoumission() {
        return dateSoumission;
    }

    public void setDateSoumission(String dateSoumission) {
        this.dateSoumission = dateSoumission;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public Rapport(int rapportId, String niveau, String titre, String auteur, String module, String dateSoumission, float noteRapport) {
        this.rapportId = rapportId;
        this.niveau = niveau;
        this.titre = titre;
        this.auteur = auteur;
        this.module = module;
        this.dateSoumission = dateSoumission;
        this.noteRapport = noteRapport;
    }

    public Rapport(String niveau, String titre, String auteur, String module, float noteRapport) {
        this.niveau = niveau;
        this.titre = titre;
        this.auteur = auteur;
        this.module = module;
        this.noteRapport = noteRapport;
    }
}

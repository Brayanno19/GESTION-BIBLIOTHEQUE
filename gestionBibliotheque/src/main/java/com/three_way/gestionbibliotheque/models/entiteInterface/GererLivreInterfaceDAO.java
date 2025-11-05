package com.three_way.gestionbibliotheque.models.entiteInterface;

import com.three_way.gestionbibliotheque.models.entites.Livres;

import java.util.List;

public interface GererLivreInterfaceDAO {
    public int ajouterLivre(Livres livres);
    public boolean modifierLivre(Livres livres);
    public boolean supprimerLivre(int idLivre);
    public boolean supprimerLivres(List<Integer> integerList);
    public List<Livres> getAllLivre();
    public Livres getLivre(int idLivre);
    public List<Livres> getLivreWithInfo(String infoLivre);
    public void incrementationNombreExemplaire(int idLivre);
    public void decrementNombreExemplaire(int idLivre);
    public List<String> getNameIdLivres();
}

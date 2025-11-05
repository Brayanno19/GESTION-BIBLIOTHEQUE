package com.three_way.gestionbibliotheque.models.entiteInterface;

import com.three_way.gestionbibliotheque.models.entites.Categories;

import java.util.List;

public interface CategorieInterfaceDAO {
    public  int newCategorie(Categories categories);
    public List<String> getAllNameCategorie();
    public void supprimerCategorie(int idCategorie);
    public boolean supprimerListe(List<Integer> listeId);
    public boolean modifierCategorie(Categories categories);
    public Categories getCategorie(String nomCategorie);
    public List<Categories> getAllCategories();
    public void incrementNombreLivre(String nomCategorie);
    public void decrementNombreLivre(String nomCategorie);
}

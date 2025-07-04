package com.three_way.gestionbibliotheque.models.entiteInterface;

import com.three_way.gestionbibliotheque.models.entites.Categories;

import java.util.List;

public interface CategorieInterfaceDAO {
    public  boolean newCategorie(Categories categories);
    public List<String> getAllNameCategorie();
    public boolean supprimerCategorie(int idCategorie);
    public boolean modifierCategorie(int idCategorie);
    public Categories getCategorie(String nomCategorie);
    public List<Categories> getAllCategories();
    public void incrementNombreLivre(String nomCategorie);
    public void decrementNombreLivre(String nomCategorie);
}

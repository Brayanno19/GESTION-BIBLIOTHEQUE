package com.three_way.gestionbibliotheque.models.entiteService;

import com.three_way.gestionbibliotheque.models.entiteInterface.CategorieInterfaceDAO;
import com.three_way.gestionbibliotheque.models.entites.Categories;

import java.util.List;

public class CategorieServiceDAO implements CategorieInterfaceDAO {
    @Override
    public boolean newCategorie(Categories categories) {
        return false;
    }

    @Override
    public List<String> getAllNameCategorie() {
        return List.of();
    }

    @Override
    public boolean supprimerCategorie(int idCategorie) {
        return false;
    }

    @Override
    public boolean modifierCategorie(int idCategorie) {
        return false;
    }

    @Override
    public Categories getCategorie(String nomCategorie) {
        return null;
    }

    @Override
    public List<Categories> getAllCategories() {
        return List.of();
    }

    @Override
    public void incrementNombreLivre(String nomCategorie) {

    }

    @Override
    public void decrementNombreLivre(String nomCategorie) {

    }
}

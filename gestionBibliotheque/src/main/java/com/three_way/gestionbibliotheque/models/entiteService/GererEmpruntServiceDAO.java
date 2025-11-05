package com.three_way.gestionbibliotheque.models.entiteService;

import com.three_way.gestionbibliotheque.models.entiteInterface.GererEmpuntInterfaceDAO;
import com.three_way.gestionbibliotheque.models.entites.Emprunt;

import java.util.List;

public class GererEmpruntServiceDAO implements GererEmpuntInterfaceDAO {
    @Override
    public int newEmprunt(Emprunt emprunt) {
        return 0;
    }

    @Override
    public boolean validerEmprunt(int idEmprunt) {
        return false;
    }

    @Override
    public List<Emprunt> getAllEmprunts() {
        return List.of();
    }

    @Override
    public Emprunt getOnEmprunt(int idEmprunt) {
        return null;
    }

    @Override
    public boolean modifierEmprunt(Emprunt emprunt) {
        return false;
    }

    @Override
    public boolean supprimerEmprunt(int idEmprunt) {
        return false;
    }
}

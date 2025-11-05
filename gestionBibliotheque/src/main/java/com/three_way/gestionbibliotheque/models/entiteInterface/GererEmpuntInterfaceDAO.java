package com.three_way.gestionbibliotheque.models.entiteInterface;

import com.three_way.gestionbibliotheque.models.entites.Emprunt;

import java.util.List;

public interface GererEmpuntInterfaceDAO {
    public int newEmprunt(Emprunt emprunt);
    public boolean validerEmprunt(int idEmprunt);
    public List<Emprunt> getAllEmprunts();
    public Emprunt getOnEmprunt(int idEmprunt);
    public boolean modifierEmprunt(Emprunt emprunt);
    public boolean supprimerEmprunt(int idEmprunt);
}

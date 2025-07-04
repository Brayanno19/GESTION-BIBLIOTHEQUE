package com.three_way.gestionbibliotheque.models.entiteInterface;

import com.three_way.gestionbibliotheque.models.entites.Bibliothecaire;

public interface AuthentificationInterfaceDAO {
    public boolean registerBibliothecaire(Bibliothecaire bibliothecaire);
    public int loginBibliothecaire(String nameOrEmail, String password);

}

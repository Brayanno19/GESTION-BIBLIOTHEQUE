package com.three_way.gestionbibliotheque.models.entiteInterface;

import com.three_way.gestionbibliotheque.models.entites.Exemplaires;

import java.util.List;

public interface ExemplaireInterface {

    public List<Exemplaires> getAllExemplaire();
    public boolean ajouterExamplaire(Exemplaires exemplaires);
    public boolean deleteExamplaire(List<Integer> integerList);
    public boolean modificationExamplaire(Exemplaires exemplaires);
    public List<Exemplaires> getExemplaireInfo(String info);
}

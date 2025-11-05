package com.three_way.gestionbibliotheque.models.entiteInterface;

import com.three_way.gestionbibliotheque.models.entites.Rapport;

import java.util.List;

public interface GererRapportInterfaceDAO {
    public int ajouterRapport(Rapport rapport);
    public boolean supprimerRapport(int idRapport);
    public List<Rapport> getAllRapport();
    public List<Rapport> getRapportWithInfo( String info);
    public List<Rapport> getAllRapportL2();
    public List<Rapport> getAllRapportL1();
    public List<Rapport> getAllRapportL3();
    public boolean deleteRapports(List<Integer> idListe);

}

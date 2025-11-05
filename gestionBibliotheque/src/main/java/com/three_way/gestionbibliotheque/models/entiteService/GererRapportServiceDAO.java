package com.three_way.gestionbibliotheque.models.entiteService;

import com.three_way.gestionbibliotheque.models.entiteInterface.GererRapportInterfaceDAO;
import com.three_way.gestionbibliotheque.models.entites.Rapport;

import java.util.List;

public class GererRapportServiceDAO implements GererRapportInterfaceDAO {
    @Override
    public int ajouterRapport(Rapport rapport) {
        return 0;
    }

    @Override
    public boolean supprimerRapport(int idRapport) {
        return false;
    }

    @Override
    public List<Rapport> getAllRapport() {
        return List.of();
    }

    @Override
    public List<Rapport> getRapportWithInfo(String info) {
        return List.of();
    }

    @Override
    public List<Rapport> getAllRapportL2() {
        return List.of();
    }

    @Override
    public List<Rapport> getAllRapportL1() {
        return List.of();
    }

    @Override
    public List<Rapport> getAllRapportL3() {
        return List.of();
    }

    @Override
    public boolean deleteRapports(List<Integer> idListe) {
        return false;
    }
}

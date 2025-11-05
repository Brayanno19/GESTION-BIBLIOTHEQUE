package com.three_way.gestionbibliotheque.models.entiteService;

import com.three_way.gestionbibliotheque.database.DataBase;
import com.three_way.gestionbibliotheque.models.entiteInterface.ExemplaireInterface;
import com.three_way.gestionbibliotheque.models.entites.Categories;
import com.three_way.gestionbibliotheque.models.entites.Exemplaires;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ExemplaireServiceDAO implements ExemplaireInterface {

    private final String COLUMN_ID ="exemplaire_id";
    private final String COLUMN_ID_LIVRE ="id_livre";
    private final String COLUMN_IBSN ="ibsn";
    private final String COLUMN_STATUT ="statut_exemplaire";
    private final String COLUMN_PREVENANCE ="provenance";
    @Override
    public List<Exemplaires> getAllExemplaire() {
        String sql = "SELECT * FROM exemplaires";
        List<Exemplaires> exemplairesList = new ArrayList<>();
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            ResultSet resultSet = pstmt.executeQuery();

            while (resultSet.next())
            {
                exemplairesList.add(new Exemplaires(resultSet.getInt(COLUMN_ID),resultSet.getInt(COLUMN_ID_LIVRE),resultSet.getString(COLUMN_IBSN),resultSet.getString(COLUMN_STATUT),resultSet.getString(COLUMN_PREVENANCE)));
            }
            return exemplairesList;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean ajouterExamplaire(Exemplaires exemplaires) {

        String sql = "INSERT INTO exemplaires("+
                COLUMN_ID_LIVRE +" ,"+
                COLUMN_IBSN+" ,"+
                COLUMN_STATUT+ " ,"+
                COLUMN_PREVENANCE+") VALUES(? ,? ,? ,?)";
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setInt(1,exemplaires.getId_livre());
            pstmt.setString(2,exemplaires.getIbsn());
            pstmt.setString(3,exemplaires.getStatut_exemplaire());
            pstmt.setString(4,exemplaires.getPrevenance());
            pstmt.executeUpdate();
            return  true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteExamplaire(List<Integer> integerList) {
        try{
            for(int idLivre : integerList){
                supprime(idLivre);
            }
            return true;
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return  false;
    }

    @Override
    public boolean modificationExamplaire(Exemplaires exemplaires) {
        String sql = "UPDATE exemplaires SET "+
                COLUMN_IBSN +"=? ,SET"+
                COLUMN_STATUT +"=? ,SET"+
                COLUMN_PREVENANCE +"=?"+
                " WHERE "+ COLUMN_ID +"=?";
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1,exemplaires.getIbsn());
            pstmt.setString(2,exemplaires.getStatut_exemplaire());
            pstmt.setString(3,exemplaires.getPrevenance());
            pstmt.setInt(4,exemplaires.getExemplaire_id());
            pstmt.executeUpdate();
            return  true;
        }catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Exemplaires> getExemplaireInfo(String info) {
        List<Exemplaires> maListe = new ArrayList<>();

        String sql = "SELECT e.* FROM exemplaires e" +
                "INNER JOIN livres l ON l.livre_id = e.id_livre"+
                "WHERE e." + COLUMN_IBSN + " LIKE ? " +
                "OR e." + COLUMN_STATUT + " LIKE ? " +
                "OR e." + COLUMN_PREVENANCE + " LIKE ?"+
                "OR l.titre LIKE ?";

        try (Connection connection = DataBase.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            String keyword = "%" + info + "%";

            pstmt.setString(1, keyword);
            pstmt.setString(2, keyword);
            pstmt.setString(3, keyword);
            pstmt.setString(4, keyword);

            ResultSet resultSet = pstmt.executeQuery();

            while (resultSet.next()) {
                maListe.add(new Exemplaires(
                        resultSet.getInt(COLUMN_ID),
                        resultSet.getInt(COLUMN_ID_LIVRE),
                        resultSet.getString(COLUMN_IBSN),
                        resultSet.getString(COLUMN_STATUT),
                        resultSet.getString(COLUMN_PREVENANCE)
                ));
            }

        } catch (Exception e) {
            System.err.println("Erreur dans la fonction de recherche globale des exemplaires");
            e.printStackTrace();
        }

        return maListe;
    }


    private void supprime(int id)throws Exception{
        Connection connection= DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement("DELETE FROM exemplaires WHERE "+COLUMN_ID +"=?");
        pstmt.setInt(1,id);
        pstmt.executeUpdate();
    }
}

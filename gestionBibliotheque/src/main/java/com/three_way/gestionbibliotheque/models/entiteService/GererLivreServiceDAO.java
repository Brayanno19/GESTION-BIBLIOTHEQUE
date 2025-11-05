package com.three_way.gestionbibliotheque.models.entiteService;

import com.three_way.gestionbibliotheque.database.DataBase;
import com.three_way.gestionbibliotheque.models.entiteInterface.GererLivreInterfaceDAO;
import com.three_way.gestionbibliotheque.models.entites.Livres;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GererLivreServiceDAO implements GererLivreInterfaceDAO {
    private final String COLUMN_ID = "livre_id";
    private final String COLUMN_TITRE = "titre";
    private final String COLUMN_SOUS_TITRE = "sous_titre";
    private final String COLUMN_AUTEUR = "auteur_principal";
    private final String COLUMN_ANNEE_PUBLICATION = "annee_publication";
    private final String COLUMN_EDITEUR = "editeur";
    private final String COLUMN_LANGUE ="langue";
    private final String COLUMN_NOMBRE_PAGES = "nombre_pages";
    private final String COLUMN_RESUME = "resume";
    private final String COLUMN_NOM_CATEGORIE = "nom_categorie";
    private final String COLUMN_DATE_AJOUT = "date_ajout_catalogue";
    private final String COLUMN_NOMBRE_EXEMPLAIRES = "nombre_exemplaires";


    @Override
    public int ajouterLivre(Livres livres) {
        String sql = "INSERT INTO livres("+COLUMN_TITRE+", "+COLUMN_SOUS_TITRE+", "+COLUMN_AUTEUR+", "+COLUMN_ANNEE_PUBLICATION+", "+
                COLUMN_EDITEUR+", "+COLUMN_LANGUE+", "+COLUMN_NOMBRE_PAGES+", "+COLUMN_RESUME+", "+COLUMN_NOM_CATEGORIE+", "+COLUMN_NOMBRE_EXEMPLAIRES+") "+
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int newId=-1;
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,livres.getTitre());
            pstmt.setString(2,livres.getSousTitre());
            pstmt.setString(3,livres.getAuteurPrincipale());
            pstmt.setString(4,livres.getAnneePublication());
            pstmt.setString(5, livres.getEditeur());
            pstmt.setString(6, livres.getLangue());
            pstmt.setInt(7,livres.getNombrePage());
            pstmt.setString(8, livres.getResume());
            pstmt.setString(9,livres.getNomCategorie());
            pstmt.setInt(10,livres.getNombreExemplaire());

            if(pstmt.executeUpdate() > 0){
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) newId=rs.getInt(1);
            }
        }catch (Exception e)
        {
            System.err.println("Erreur lors de l'ajout du livre");
            e.printStackTrace();
        }
        return newId;
    }

    @Override
    public boolean modifierLivre(Livres livres) {
        String sql = "UPDATE FROM livres " +
                "SET "+ COLUMN_TITRE + "= ?" +
                ", SET "+ COLUMN_SOUS_TITRE+ "= ?" +
                ", SET "+ COLUMN_AUTEUR+ "= ?" +
                ", SET "+ COLUMN_ANNEE_PUBLICATION+ "= ?" +
                ", SET "+ COLUMN_EDITEUR+ "= ?" +
                ", SET "+ COLUMN_LANGUE+ "= ?" +
                ", SET "+ COLUMN_NOMBRE_PAGES+ "= ?" +
                ", SET "+ COLUMN_RESUME+ "= ?" +
                ", SET "+ COLUMN_NOM_CATEGORIE+ "= ?" +
                ", SET "+ COLUMN_NOMBRE_EXEMPLAIRES+ "= ? "+
                " WHERE "+ COLUMN_ID +"=?";
        try(Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,livres.getTitre());
            pstmt.setString(2,livres.getSousTitre());
            pstmt.setString(3,livres.getAuteurPrincipale());
            pstmt.setString(4,livres.getAnneePublication());
            pstmt.setString(5, livres.getEditeur());
            pstmt.setString(6, livres.getLangue());
            pstmt.setInt(7,livres.getNombrePage());
            pstmt.setString(8, livres.getResume());
            pstmt.setString(9,livres.getNomCategorie());
            pstmt.setInt(10,livres.getNombreExemplaire());
            pstmt.setInt(11,livres.getId());

            pstmt.executeUpdate();
            return true;
        }
        catch (Exception e)
        {
           System.err.println("Erreur lors de la modification des informations du livres");
            return false;
        }

    }

    @Override
    public boolean supprimerLivre(int idLivre) {
        String sql = "DELETE FROM livres WHERE "+COLUMN_ID+ " = ?";
        try(Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setInt(1,idLivre);
            pstmt.executeUpdate();
            return true;
        }catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }
    }

    private void deleteLivres(int idLivre) throws SQLException
    {
        String sql = "DELETE FROM livres WHERE "+COLUMN_ID+ " = ?";
        Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql);
        pstmt.setInt(1,idLivre);
        pstmt.executeUpdate();
    }

    @Override
    public boolean supprimerLivres(List<Integer> integerList) {
        try {
            for (int id : integerList)
            {
                deleteLivres(id);
            }
            return true;
        }catch (Exception e)
        {
            System.err.println("Erreur lors de la suppression des livres");
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Livres> getAllLivre() {
        List<Livres> livresList = new ArrayList<>();
        String sql = "SELECT * FROM livres";
        try(Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql)) {
           ResultSet  resultSet = pstmt.executeQuery();

           while (resultSet.next())
           {
               livresList.add(new Livres(
                       resultSet.getInt(COLUMN_ID),
                       resultSet.getInt(COLUMN_NOMBRE_EXEMPLAIRES),
                       resultSet.getString("date_ajout_catalogue"),
                       resultSet.getString(COLUMN_RESUME),
                       resultSet.getInt(COLUMN_NOMBRE_PAGES),
                       resultSet.getString(COLUMN_LANGUE),
                       resultSet.getString(COLUMN_EDITEUR),
                       resultSet.getString(COLUMN_ANNEE_PUBLICATION),
                       resultSet.getString(COLUMN_AUTEUR),
                       resultSet.getString(COLUMN_SOUS_TITRE),
                       resultSet.getString(COLUMN_TITRE)
               ));
           }

        }catch (Exception e)
        {
            System.err.println("Erreur lors de la recuperation des livres");
            e.printStackTrace();
        }
        return  livresList;
    }

    @Override
    public Livres getLivre(int idLivre) {
        String sql = "SELECT * FROM livres WHERE "+COLUMN_ID+"=?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setInt(1,idLivre);

            ResultSet resultSet = pstmt.executeQuery();
            if (resultSet.next())
            {
                return new Livres(
                        resultSet.getInt(COLUMN_ID),
                        resultSet.getInt(COLUMN_NOMBRE_EXEMPLAIRES),
                        resultSet.getString("date_ajout_catalogue"),
                        resultSet.getString(COLUMN_RESUME),
                        resultSet.getInt(COLUMN_NOMBRE_PAGES),
                        resultSet.getString(COLUMN_LANGUE),
                        resultSet.getString(COLUMN_EDITEUR),
                        resultSet.getString(COLUMN_ANNEE_PUBLICATION),
                        resultSet.getString(COLUMN_AUTEUR),
                        resultSet.getString(COLUMN_SOUS_TITRE),
                        resultSet.getString(COLUMN_TITRE)
                );
            }
            return null;
        }catch (Exception e)
        {
            return null;
        }
    }

    @Override
    public List<Livres> getLivreWithInfo(String infoLivre) {
        List<Livres> livresList = new ArrayList<>();
        String sql = "SELECT * FROM livres WHERE "+
                COLUMN_EDITEUR + " LIKE ? OR " +
                COLUMN_RESUME + " LIKE ? OR " +
                COLUMN_LANGUE + " LIKE ? OR " +
                COLUMN_AUTEUR + " LIKE ? OR " +
                COLUMN_NOM_CATEGORIE + " LIKE ? OR " +
                COLUMN_TITRE + " LIKE ? OR " +
                COLUMN_ANNEE_PUBLICATION + " LIKE ? OR " +
                COLUMN_NOM_CATEGORIE + " LIKE ? OR " +
                COLUMN_SOUS_TITRE + " LIKE ? OR ";
        try (Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1,"%"+infoLivre+"%");
            pstmt.setString(2,"%"+infoLivre+"%");
            pstmt.setString(3,"%"+infoLivre+"%");
            pstmt.setString(4,"%"+infoLivre+"%");
            pstmt.setString(5,"%"+infoLivre+"%");
            pstmt.setString(6,"%"+infoLivre+"%");
            pstmt.setString(7,"%"+infoLivre+"%");
            pstmt.setString(8,"%"+infoLivre+"%");
            pstmt.setString(9,"%"+infoLivre+"%");

            ResultSet resultSet = pstmt.executeQuery();
            while (resultSet.next())
            {
                livresList.add(new Livres(
                        resultSet.getInt(COLUMN_ID),
                        resultSet.getInt(COLUMN_NOMBRE_EXEMPLAIRES),
                        resultSet.getString("date_ajout_catalogue"),
                        resultSet.getString(COLUMN_RESUME),
                        resultSet.getInt(COLUMN_NOMBRE_PAGES),
                        resultSet.getString(COLUMN_LANGUE),
                        resultSet.getString(COLUMN_EDITEUR),
                        resultSet.getString(COLUMN_ANNEE_PUBLICATION),
                        resultSet.getString(COLUMN_AUTEUR),
                        resultSet.getString(COLUMN_SOUS_TITRE),
                        resultSet.getString(COLUMN_TITRE)
                ));
            }
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return livresList;
    }

    @Override
    public void incrementationNombreExemplaire(int idLivre) {
        String sql = " UPDATE livres SET "+ COLUMN_NOMBRE_EXEMPLAIRES+"= " + COLUMN_NOMBRE_EXEMPLAIRES+"+1"+
                " WHERE "+COLUMN_ID +"=?";
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1,idLivre);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void decrementNombreExemplaire(int idLivre) {
        String sql = " UPDATE livres SET "+ COLUMN_NOMBRE_EXEMPLAIRES+"= " + COLUMN_NOMBRE_EXEMPLAIRES+"-1"+
                " WHERE "+COLUMN_ID +"=?";
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1,idLivre);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public List<String> getNameIdLivres() {
        String sql = "SELECT "+COLUMN_ID+" ,"+COLUMN_TITRE+" FROM livres";
        List<String> stringList = new ArrayList<>();

        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)) {
            ResultSet resultSet = pstmt.executeQuery();

            while (resultSet.next())
            {
                stringList.add(new StringBuilder(resultSet.getInt(COLUMN_ID)+" "+resultSet.getString(COLUMN_TITRE)).toString());
            }
            return stringList;
        }catch (Exception e){
            e.printStackTrace();
            return List.of();
        }
    }

    public String getNameLivre(int idLivre) throws Exception{
        String sql = "SELECT "+ COLUMN_TITRE +" FROM livres WHERE "+ COLUMN_ID + "=?";

        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1,idLivre);
            ResultSet resultSet = pstmt.executeQuery();
            if (resultSet.next()){
                return resultSet.getString(COLUMN_TITRE);
            }
            return "";
        }catch (Exception e){
            e.printStackTrace();
            return "";
        }
    }

    public List<String> getNameLivres(List<Integer> integerList){
        List<String> stringList = new ArrayList<>();
        try {
            for(int id : integerList){
                stringList.add(getNameLivre(id));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return stringList;
    }
}

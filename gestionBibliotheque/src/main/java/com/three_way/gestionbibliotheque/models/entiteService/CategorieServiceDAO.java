package com.three_way.gestionbibliotheque.models.entiteService;

import com.three_way.gestionbibliotheque.database.DataBase;
import com.three_way.gestionbibliotheque.models.entiteInterface.CategorieInterfaceDAO;
import com.three_way.gestionbibliotheque.models.entites.Categories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategorieServiceDAO implements CategorieInterfaceDAO {

    private final String COLUMN_ID ="categorie_id";
    private final String COLUMN_NOM ="nom_categorie";
    private final String COLUMN_DESCRIPTION ="description_categorie";
    private final String COLUMN_NOMBRE_LIVRES ="nombre_livres";

    @Override
    public int newCategorie(Categories categories) {

        String sql = "INSERT INTO categories("+
                COLUMN_NOM +" ,"+
                COLUMN_DESCRIPTION+") VALUES(? ,?)";
        int idCategorie = -1;
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1,categories.getNom_categorie());
            pstmt.setString(2,categories.getDescription_categorie());

            if (pstmt.executeUpdate()>0)
            {
                ResultSet resultSet = pstmt.getGeneratedKeys();
                if (resultSet.next()) idCategorie = resultSet.getInt(COLUMN_ID);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return  idCategorie;
    }

    @Override
    public List<String> getAllNameCategorie() {

        List<String> stringList = new ArrayList<>();

        String sql = "SELECT "+ COLUMN_NOM + " FROM categories";

        try(Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            ResultSet resultSet = pstmt.executeQuery();

            while (resultSet.next())
            {
                stringList.add(resultSet.getString(COLUMN_NOM));
            }
            return stringList;
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return stringList;
    }

    @Override
    public void supprimerCategorie(int idCategorie) {
        try(Connection connection= DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement("DELETE FROM categories WHERE "+COLUMN_ID +"=?"))
        {
            pstmt.setInt(1,idCategorie);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public boolean supprimerListe(List<Integer> listeId) {
        try{
            for(int idLivre : listeId){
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
    public boolean modifierCategorie(Categories categories) {
        String sql = "UPDATE categories SET "+
                COLUMN_NOM +"=? ,SET"+
                COLUMN_DESCRIPTION +"=?"+
                " WHERE "+ COLUMN_ID +"=?";
        try(Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1,categories.getNom_categorie());
            pstmt.setString(2,categories.getDescription_categorie());
            pstmt.setInt(3,categories.getCategorieId());
            pstmt.executeUpdate();
            return  true;
        }catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }

    }

    @Override
    public Categories getCategorie(String nomCategorie) {
        String sql = "SELECT * FROM categories WHERE"+
                COLUMN_NOM+ "=? OR "+
                COLUMN_DESCRIPTION +"=?";
        try(Connection connection = DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1,nomCategorie);
            pstmt.setString(2,nomCategorie);

            ResultSet resultSet = pstmt.executeQuery();

            if (resultSet.next())
            {
                return new Categories(resultSet.getInt(COLUMN_ID),resultSet.getString(COLUMN_NOM),resultSet.getString(COLUMN_DESCRIPTION),resultSet.getInt(COLUMN_NOMBRE_LIVRES));
            }
            return null;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }

    }

    @Override
    public List<Categories> getAllCategories() {

        String sql = "SELECT * FROM categories";
        List<Categories> categoriesList = new ArrayList<>();
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            ResultSet resultSet = pstmt.executeQuery();

            while (resultSet.next())
            {
                categoriesList.add(new Categories(resultSet.getInt(COLUMN_ID),resultSet.getString(COLUMN_NOM),resultSet.getString(COLUMN_DESCRIPTION),resultSet.getInt(COLUMN_NOMBRE_LIVRES)));
            }
            return categoriesList;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void incrementNombreLivre(String nomCategorie) {
        String sql = " UPDATE categories SET "+ COLUMN_NOMBRE_LIVRES+"= " + COLUMN_NOMBRE_LIVRES+"+1"+
                " WHERE "+COLUMN_NOM +"=?";
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,nomCategorie);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void decrementNombreLivre(String nomCategorie) {
        String sql = " UPDATE categories SET "+COLUMN_NOMBRE_LIVRES +"="+COLUMN_NOMBRE_LIVRES+"-1"+
                "WHERE "+ COLUMN_NOM +"=?";
        try(Connection connection = DataBase.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,nomCategorie);
            pstmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void supprime(int id)throws Exception{
        Connection connection= DataBase.getConnection();
        PreparedStatement pstmt = connection.prepareStatement("DELETE FROM categories WHERE "+COLUMN_ID +"=?");
        pstmt.setInt(1,id);
        pstmt.executeUpdate();
    }
}

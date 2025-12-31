package Model.DAO;

import Model.CategorieProduit;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CategorieProduitDAO extends DAO<CategorieProduit, String>{

    @Override
    public CategorieProduit find(String nomCategorie) {
        CategorieProduit categorie = null;
        String query = "SELECT * FROM categorieProduit WHERE nomCategorie = ?";
        try (PreparedStatement pstmt = connect.prepareStatement(query)) {
            pstmt.setString(1, nomCategorie);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String description = rs.getString("description");
                    categorie = new CategorieProduit(nomCategorie, description);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categorie;
    }

    @Override
    public CategorieProduit create(CategorieProduit obj) {
        return null;
    }

    @Override
    public CategorieProduit update(CategorieProduit obj) {
        return null;
    }

    @Override
    public void delete(CategorieProduit obj) {

    }

    public List<CategorieProduit> getAllCategorieProduit() {
        List<CategorieProduit> categories = new ArrayList<>();
        String query = "SELECT * FROM categorieProduit";

        try {
            Statement stmt = connect.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                String nomCategorie = rs.getString("nomCategorie");
                String description = rs.getString("description");
                CategorieProduit categorie = new CategorieProduit(nomCategorie, description);
                categories.add(categorie);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }

}

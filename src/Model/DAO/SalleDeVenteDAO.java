package Model.DAO;

import Model.SalleDeVente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SalleDeVenteDAO extends DAO<SalleDeVente, Integer> {
    @Override
    public SalleDeVente find(Integer id) {
        return null;
    }

    public List<SalleDeVente> getAllSaleRooms() {
        List<SalleDeVente> salles = new ArrayList<>();
        String query = "SELECT * FROM salleVente";
        try {
            PreparedStatement pstmt = this.connect.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int idSalle = rs.getInt("idSalle");
                String nomSalle = rs.getString("nomSalle");
                String categorie = rs.getString("nomCategorie");
                SalleDeVente salle = new SalleDeVente(idSalle, nomSalle, categorie);
                salles.add(salle);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return salles;
    }

    @Override
    public SalleDeVente create(SalleDeVente obj) {
        String checkQuery = "SELECT COUNT(*) FROM salleVente WHERE nomSalle = ?";
        String insertQuery = "INSERT INTO salleVente (nomSalle, nomCategorie) VALUES (?, ?)";

        try {
            // Vérification si une salle avec le même nom existe déjà
            PreparedStatement checkStmt = this.connect.prepareStatement(checkQuery);
            checkStmt.setString(1, obj.getNomSalle());
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            int count = rs.getInt(1);
            checkStmt.close();

            if (count > 0) {
                // Une salle avec le même nom existe déjà, retournez null
                return null;
            }

            // Insérer la nouvelle salle
            PreparedStatement pstmt = this.connect.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, obj.getNomSalle());
            pstmt.setString(2, obj.getCategorie());
            pstmt.executeUpdate();

            // Récupération de la clé générée
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    obj.setIdSalle(generatedKeys.getInt(1));
                }
            }
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }

    @Override
    public SalleDeVente update(SalleDeVente obj) {
        return null;
    }

    @Override
    public void delete(SalleDeVente obj) {

    }

    public SalleDeVente getSaleFromName(String name) {
        String query = "SELECT * FROM salleVente WHERE nomSalle = ?";
        SalleDeVente salle = null;

        try {
            PreparedStatement statement = connect.prepareStatement(query);
            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                int id = resultSet.getInt("idSalle");
                String nom = resultSet.getString("nomSalle");
                String categorie = resultSet.getString("nomCategorie");
                salle = new SalleDeVente(id, nom, categorie);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return salle;
    }

}

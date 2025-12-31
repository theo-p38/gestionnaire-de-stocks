package Model.DAO;

import Model.Utilisateur;
import Model.Vente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VenteDAO  extends DAO<Vente, Integer>{

    @Override
    public Vente find(Integer id) {
        return null;
    }

    @Override
    public Vente update(Vente obj) {
        return null;
    }

    @Override
    public void delete(Vente obj) {

    }

    public Vente create(Vente obj) {
        String query = "INSERT INTO vente (salle, produit, duree, utilisateur, stockVendu) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement statement = connect.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            statement.setInt(1, obj.getSalle());
            statement.setInt(2, obj.getProduit());
            statement.setInt(3, obj.getDuree());
            statement.setString(4, obj.getUtilisateur());
            statement.setInt(5, obj.getStockVendu());
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                // Récupérer l'ID généré pour la nouvelle vente
                ResultSet generatedKeys = statement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int idVente = generatedKeys.getInt(1);
                    obj.setIdVente(idVente);
                }
            }
        } catch (SQLException e) {
            obj = null;
            e.printStackTrace();
        }
        return obj;
    }


    public List<Vente> getAllSalesForGivenRoom(int roomId) {
        List<Vente> sales = new ArrayList<>();
        String query = "SELECT * FROM vente WHERE salle = ?";
        try {
            PreparedStatement statement = connect.prepareStatement(query);
            statement.setInt(1, roomId);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int idVente = resultSet.getInt("idVente");
                int salle = resultSet.getInt("salle");
                int produit = resultSet.getInt("produit");
                int duree = resultSet.getInt("duree");
                String utilisateur = resultSet.getString("utilisateur");
                int stockVendu = resultSet.getInt("stockVendu");

                Vente vente = new Vente(salle, produit, duree, utilisateur, stockVendu);
                vente.setIdVente(idVente);
                sales.add(vente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sales;
    }
}

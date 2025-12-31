package Model.DAO;

import Model.CaracteristiquesInfos;

import java.lang.reflect.Array;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CaracteriqueInfosDAO extends DAO<CaracteristiquesInfos, Object>{
    @Override
    public CaracteristiquesInfos find(Object id) {
        return null;
    }

    @Override
    public CaracteristiquesInfos create(CaracteristiquesInfos caracteristique) {
        String query = "INSERT INTO caracteristiqueinfos (produit, caracteristique, valeur) VALUES (?, ?, ?)";

        try {
            PreparedStatement preparedStatement = connect.prepareStatement(query);
            preparedStatement.setInt(1, caracteristique.getProduit());
            preparedStatement.setString(2, caracteristique.getCaracteristique());
            preparedStatement.setString(3, caracteristique.getValeur());

            int rowsInserted = preparedStatement.executeUpdate();
            if (rowsInserted > 0) {
                return caracteristique;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return caracteristique;
    }

    @Override
    public CaracteristiquesInfos update(CaracteristiquesInfos obj) {
        return null;
    }

    @Override
    public void delete(CaracteristiquesInfos obj) {

    }

    public List<CaracteristiquesInfos> getAllCharesticsFromProductId(Integer productId) {
        List<CaracteristiquesInfos> caracteristiques = new ArrayList<>();
        String query = "SELECT * FROM caracteristiqueinfos WHERE produit = ?";

        try {
            PreparedStatement preparedStatement = connect.prepareStatement(query);
            preparedStatement.setInt(1, productId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                CaracteristiquesInfos caracteristique = new CaracteristiquesInfos();
                caracteristique.setProduit(resultSet.getInt("produit"));
                caracteristique.setCaracteristique(resultSet.getString("caracteristique"));
                caracteristique.setValeur(resultSet.getString("valeur"));
                caracteristiques.add(caracteristique);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return caracteristiques;
    }
}
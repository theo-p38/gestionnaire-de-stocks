package Model.DAO;

import Model.Produit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO extends DAO<Produit, Integer>{
    @Override
    public Produit find(Integer id) {
        Produit produit = null;
        String query = "SELECT * FROM produit WHERE idProduit = ?";
        try {
            Connection connect = ConnectionOracle.getInstance();
            PreparedStatement pstmt = connect.prepareStatement(query);
            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                    String nomProduit = rs.getString("nomProduit");
                    double prixRevient = rs.getDouble("prixRevient");
                    int stock = rs.getInt("stock");
                    String proprietaire = rs.getString("proprietaire");
                    String categorie = rs.getString("categorie");
                    produit = new Produit(nomProduit, prixRevient, proprietaire, categorie, stock);
                    produit.setIdProduit(id);
                }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return produit;
    }

    @Override
    public Produit update(Produit obj) {
        String query = "UPDATE produit SET nomProduit = ?, prixRevient = ?, stock = ?, proprietaire = ?, categorie = ? WHERE idProduit = ?";
        try {
            PreparedStatement pstmt = this.connect.prepareStatement(query);
            pstmt.setString(1, obj.getNomProduit());
            pstmt.setDouble(2, obj.getPrixRevient());
            pstmt.setInt(3, obj.getStock());
            pstmt.setString(4, obj.getProprietaire());
            pstmt.setString(5, obj.getCategorie());
            pstmt.setInt(6, obj.getIdProduit());
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                return obj;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }

    @Override
    public void delete(Produit produit) {
        try {
            String query = "DELETE FROM produit WHERE idProduit = ?";
            PreparedStatement preparedStatement = connect.prepareStatement(query);
            preparedStatement.setInt(1, produit.getIdProduit());
            preparedStatement.executeUpdate();
            preparedStatement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Produit create(Produit obj) {
        String query = "INSERT INTO produit (nomProduit, prixRevient, stock, proprietaire, categorie) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = this.connect.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, obj.getNomProduit());
            pstmt.setDouble(2, obj.getPrixRevient());
            pstmt.setInt(3, obj.getStock());
            pstmt.setString(4, obj.getProprietaire());
            pstmt.setString(5, obj.getCategorie());
            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    obj.setIdProduit(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }

    public List<Produit> getAllProductsForGivenUser(String login) {
            List<Produit> products = new ArrayList<>();
            String query = "SELECT * FROM produit where proprietaire = '" + login + "'";

            try {

                ResultSet rs = this .connect
                                    .createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)
                                    .executeQuery(query);

                    while (rs.next()) {
                        int idProduit = rs.getInt("idProduit");
                        String nomProduit = rs.getString("nomProduit");
                        double prixRevient = rs.getDouble("prixRevient");
                        int stock = rs.getInt("stock");
                        String proprietaire = rs.getString("proprietaire");
                        String categorie = rs.getString("categorie");

                        Produit product = new Produit(idProduit, nomProduit, prixRevient, stock, proprietaire, categorie);

                        products.add(product);
                    }

            } catch (SQLException e) {
                e.printStackTrace();
            }
            return products;
        }

    public boolean checkUserOwnsProduct(String productName, String owner) {
        boolean ownsProduct = false;
        String query = "SELECT COUNT(*) FROM Produit WHERE nomProduit = ? AND proprietaire = ?";
        try {
            PreparedStatement preparedStatement = connect.prepareStatement(query);
            preparedStatement.setString(1, productName);
            preparedStatement.setString(2, owner);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int count = resultSet.getInt(1);
                ownsProduct = (count > 0);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ownsProduct;
    }

    public Produit getProductFromProductAlias(String productAlias, String owner) {
        Produit produit = null;
        try {
            String query = "SELECT * FROM produit WHERE nomProduit = ? AND proprietaire = ?";
            PreparedStatement preparedStatement = connect.prepareStatement(query);
            preparedStatement.setString(1, productAlias);
            preparedStatement.setString(2, owner);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                int idProduit = rs.getInt("idProduit");
                String nomProduit = rs.getString("nomProduit");
                double prixRevient = rs.getDouble("prixRevient");
                int stock = rs.getInt("stock");
                String proprietaire = rs.getString("proprietaire");
                String categorie = rs.getString("categorie");

                produit = new Produit(idProduit, nomProduit, prixRevient, stock, proprietaire, categorie);

            }
            preparedStatement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return produit;
    }


    public List<Produit> getAllProductsForGivenCategory(String owner, String categorie) {
        List<Produit> products = new ArrayList<>();
        String query = "SELECT * FROM produit WHERE proprietaire = ? AND categorie = ?";
        try {
            PreparedStatement statement = connect.prepareStatement(query);
            statement.setString(1, owner);
            statement.setString(2, categorie);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int idProduit = resultSet.getInt("idProduit");
                String nomProduit = resultSet.getString("nomProduit");
                double prixRevient = resultSet.getDouble("prixRevient");
                int stock = resultSet.getInt("stock");
                // Proprietaire et categorie sont deja passes en parametre
                Produit product = new Produit(idProduit, nomProduit, prixRevient, stock, owner, categorie);
                products.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

}
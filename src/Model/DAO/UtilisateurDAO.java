package Model.DAO;

import Model.Utilisateur;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UtilisateurDAO extends DAO<Utilisateur, String> {
    @Override
    public Utilisateur find(String id) {
        //Langage lang = new Langage();
        Utilisateur utilisateur = null;

        try {
            ResultSet result = this .connect
                    .createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY).executeQuery("SELECT * FROM utilisateur where mail='" +  id + "'");


            if(result.first())
                utilisateur = new Utilisateur(
                                              id,
                                              result.getString("motDePasse"),
                                              result.getString("nom"),
                                              result.getString("prenom"),
                                              result.getString("adressePostale")
                                              );

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return utilisateur;
    }

    @Override
    public void delete(Utilisateur obj) {
        try {

            this.connect
                    .createStatement(
                            ResultSet.TYPE_SCROLL_INSENSITIVE,
                            ResultSet.CONCUR_UPDATABLE
                    ).executeUpdate(
                            "DELETE FROM utilisateur WHERE mail ='" + obj.getMail() + "'"
                    );

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Utilisateur create(Utilisateur obj) {
         String query = "INSERT INTO utilisateur (mail, motDePasse, nom, prenom, adressePostale)" +
                        "VALUES(?, ?, ?, ?, ?)";

        try {

            if(!this.checkUserExists(obj.getMail())){
                PreparedStatement prepare = this.connect.prepareStatement(query);
                prepare.setString(1, obj.getMail());
                prepare.setString(2, obj.getMotDePasse());
                prepare.setString(3, obj.getNom());
                prepare.setString(4, obj.getPrenom());
                prepare.setString(5, obj.getAdressePostale());

                prepare.executeUpdate();
            }else {
                throw new RuntimeException("Impossible de creer l'utilisateur " + obj.getMail() + " car, il existe déja." );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return obj;
    }

    public boolean checkUserExists(String mail) {
        String sql = "SELECT COUNT(*) FROM Utilisateur WHERE mail = ?";
        PreparedStatement preparedStatement = null;
        boolean exist = false;

        try {
            preparedStatement = this.connect.prepareStatement(sql);
            preparedStatement.setString(1, mail);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int count = resultSet.getInt(1);
                exist = count > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return exist;
    }

    public Utilisateur update(Utilisateur obj) {

        String query = "UPDATE utilisateur SET mail = '" + obj.getMail() +
                       "', motDePasse = '" + obj.getMotDePasse() +
                       "', nom = '" + obj.getNom() +
                       "', prenom = '" + obj.getPrenom() +
                       "', prenom = '" + obj.getPrenom() + "' " +
                       "where mail = '" + obj.getMail() + "'";

        System.out.println(query);

        try{
            if (checkUserExists(obj.getMail())) {
                this.connect.createStatement(
                                ResultSet.TYPE_SCROLL_INSENSITIVE,
                                ResultSet.CONCUR_UPDATABLE
                        ).executeUpdate(query);

            }else {
                throw new RuntimeException("Impossible de modifier l'utilisateur car, il n'existe pas. Utilisateur : " + obj.getMail());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }

}

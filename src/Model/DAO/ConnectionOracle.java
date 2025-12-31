package Model.DAO;

import Controller.Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionOracle {
    /**
     * URL de connexion
     */
    private static String url = "jdbc:mysql://localhost:3306/baieelectronique";
    private static String user = "baieElec";
    private static String passwd = "tester55^^";
    private static Connection connect;


    public static Connection getInstance()  {
        if(connect == null){
            try {
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                connect = DriverManager.getConnection(url, user, passwd);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return connect;
    }
}






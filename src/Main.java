import Controller.AppControllerSingleton;
import Controller.Controller;
import Model.DAO.CategorieProduitDAO;
import Model.DAO.ProduitDAO;
import Model.DAO.SalleDeVenteDAO;
import Model.DAO.VenteDAO;
import Model.Produit;
import Model.SalleDeVente;
import Model.Vente;
import View.EnchereView;
import View.SalesView;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        /*
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new EnchereView().setVisible(true);
            }
        }); */


        AppControllerSingleton instance = AppControllerSingleton.getInstance();
        Controller appController = instance.getAppController();

        appController.launchView();

    }

}

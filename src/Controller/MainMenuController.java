package Controller;

import Model.DataApp;
import Model.SalleDeVente;
import View.LoginPage;
import View.MainMenu;
import View.ProductView;
import View.SellingRoomsView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainMenuController extends Controller implements ActionListener {

    public MainMenuController() {}

    @Override
    public void launchView() {

        this.view.displayInterface();
        //ajout event ici
        ((MainMenu)this.view).getSalesRoomButton().addActionListener(this);
        ((MainMenu)this.view).getMyProductsButton().addActionListener(this);
        ((MainMenu)this.view).getLogoutButton().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //gestions des events ici
        MainMenu mainMenu = (MainMenu)this.view;

        if (e.getSource() == ((MainMenu)this.view).getSalesRoomButton()) {
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new SellingRoomsController());

            this.globalModel.updateSaleRooms();
            List<SalleDeVente> saleRooms = this.getModel().getSaleRooms();

            AppControllerSingleton.getInstance().getAppController().setView(new SellingRoomsView(
                    saleRooms,
                    this.globalModel.getCategorieProduits()
            ));
            AppControllerSingleton.getInstance().getAppController().launchView();
        } else if (e.getSource() == ((MainMenu)this.view).getMyProductsButton()) {
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new ProductController());
            AppControllerSingleton.getInstance().getAppController().setView(new ProductView(
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().getCategorieProduits(),
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().getCurrentUserProducts()
            ));
            AppControllerSingleton.getInstance().getAppController().launchView();
        } else if (e.getSource() == ((MainMenu)this.view).getLogoutButton()) {
            JOptionPane.showMessageDialog(null, "Vous avez bien été déconnecté.");
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new LoginPageController());
            AppControllerSingleton.getInstance().getAppController().setView(new LoginPage());
            AppControllerSingleton.getInstance().getAppController().launchView();

        }

    }
}

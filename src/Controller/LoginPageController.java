package Controller;

import Model.CategorieProduit;
import Model.DAO.UtilisateurDAO;
import Model.Utilisateur;
import View.LoginPage;
import View.MainMenu;
import View.UserCreationView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPageController extends Controller implements ActionListener {

    @Override
    public void launchView() {

        /* on lance la vue */
        this.view.displayInterface();
        /* ajouts des events ici */
        ((LoginPage)this.view).getLoginButton().addActionListener(this);
        ((LoginPage)this.view).getCreateAccountButton().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //login
            LoginPage view = ((LoginPage)this.view);

            if (e.getSource() == view.getLoginButton()) {
                String login = view.getUserTextField().getText();
                String password = new String(view.getPasswordField().getPassword());

                UtilisateurDAO u = new UtilisateurDAO();

                //CAS OK
                if(u.checkUserExists(login) && u.find(login).getMotDePasse().equals(password)) {

                    //on met à jour le model
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().setCurrentUser(u.find(login));
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().updateModel();

                    //redirection menu principal

                    //update singleton et la vue courante
                    this.view.closeInterface();
                    AppControllerSingleton.getInstance().setAppController(new MainMenuController());
                    AppControllerSingleton.getInstance().getAppController().setView(new MainMenu());
                    AppControllerSingleton.getInstance().getAppController().getModel().setCurrentUser(u.find(login));
                    AppControllerSingleton.getInstance().getAppController().launchView();
                }
                //cas KO
                else {
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Vos identifiants sont incorrects. Veuillez réessayer</div></html>");
                }
            }//Cas creation compte
                else if (e.getSource() == view.getCreateAccountButton()) {
                    this.view.closeInterface();
                    AppControllerSingleton.getInstance().setAppController(new UserCreationController());
                    AppControllerSingleton.getInstance().getAppController().setView(new UserCreationView());
                    AppControllerSingleton.getInstance().getAppController().launchView();
                }




        //creation utilisateur
    }
}

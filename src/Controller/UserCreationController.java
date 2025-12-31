package Controller;

import Model.DAO.UtilisateurDAO;
import Model.Utilisateur;
import Utilities.InputValidator;
import View.LoginPage;
import View.UserCreationView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserCreationController extends Controller implements ActionListener {


    @Override
    public void launchView() {
        this.view.displayInterface();
        ((UserCreationView)this.view).getBackButton().addActionListener(this);
        ((UserCreationView)this.view).getSubmitButton().addActionListener(this);
        //ajouter events
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //gestion des events
        UserCreationView view = (UserCreationView)this.view;

        //Cas retour page de login
        if (e.getSource() == ((UserCreationView)view).getBackButton()) {
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new LoginPageController());
            AppControllerSingleton.getInstance().getAppController().setView(new LoginPage());
            AppControllerSingleton.getInstance().getAppController().launchView();
        }
        //Cas envoie du formulaire
        else if(e.getSource() == ((UserCreationView)view).getSubmitButton()) {
            String mail = ((UserCreationView)view).getEmailField().getText();String firstName = ((UserCreationView)view).getFirstNameField().getText();

            String lastName = ((UserCreationView)view).getLastNameField().getText();
            String address = ((UserCreationView)view).getAddressField().getText();
            String password = new String(((UserCreationView)view).getPasswordField().getPassword());

            UtilisateurDAO u = new UtilisateurDAO();

            boolean loginAlreadyUsed = false;

            loginAlreadyUsed = u.checkUserExists(mail);

            //gestion de l'envoie du formulaire

            //Cas login déja utilisé

            if (loginAlreadyUsed) {
                JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Adresse email déja utilisée. Veuillez en utiliser une autre.</div></html>");
            }
            //Cas login pas existant
            else {
                //Cas erreur dans le formulaire
                boolean emptyField;
                boolean isValideEmail = false;
                boolean isValideFirstName = false;
                boolean isValideLastName = false;
                boolean isValideAddress = false;
                boolean isValidePassword = false;

                isValideEmail = InputValidator.isValidEmail(mail);
                isValideFirstName = InputValidator.isAlphaCharWord(firstName);
                isValideLastName = InputValidator.isAlphaCharWord(lastName);
                isValideAddress = InputValidator.isValidAddress(address);
                isValidePassword = InputValidator.isValidPassword(password);

                if (!isValideEmail) {
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Adresse email non valide. Saisir une adresse email au format valide.</div></html>");
                } else if(!isValideFirstName){
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Champ prénom incorrect. Les caractères autorisés sont A-za-z</div></html>");
                } else if (!isValideLastName){
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Champ nom incorrect. Les caractères autorisés sont A-za-z</div></html>");
                } else if (!isValideAddress) {
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Champ adresse incorrect. Les caractères autorisés sont A-za-z0-9</div></html>");
                } else if (!isValidePassword) {
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Champ mot de passe incorrect. Le mot de passe doit contenir 6 à 15 caractères.</div></html>");
                } else {
                    Utilisateur newUser = new Utilisateur(mail, password, lastName, firstName, address);
                    u.create(newUser);
                    JOptionPane.showMessageDialog(null, "L'utilisateur " + mail + " a bien été ajouté. Redirection vers la fenêtre de login.");

                    this.view.closeInterface();
                    AppControllerSingleton.getInstance().setAppController(new LoginPageController());
                    AppControllerSingleton.getInstance().getAppController().setView(new LoginPage());
                    AppControllerSingleton.getInstance().getAppController().launchView();

                }


                //Cas sans aucune erreur
            }



            /*
            emailFied
                    firstNameField
            lastName
                    address
            password */
        }
            //CAS KO

            //CAS KO
    }
}

package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends View {
    private Container container;
    private JLabel userLabel;
    private JLabel passwordLabel;
    private JTextField userTextField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton createAccountButton;

    public LoginPage() {
    }

    @Override
    public void displayInterface() {
        setTitle("Page de Connexion");
        setBounds(300, 90, 400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(true);

        container = getContentPane();
        container.setLayout(null);

        userLabel = new JLabel("Nom d'utilisateur :");
        userLabel.setBounds(50, 30, 120, 30);
        container.add(userLabel);

        passwordLabel = new JLabel("Mot de passe :");
        passwordLabel.setBounds(50, 70, 120, 30);
        container.add(passwordLabel);

        userTextField = new JTextField();
        userTextField.setBounds(180, 30, 150, 30);
        container.add(userTextField);

        passwordField = new JPasswordField();
        passwordField.setBounds(180, 70, 150, 30);
        container.add(passwordField);

        loginButton = new JButton("Connexion");
        loginButton.setBounds(140, 120, 120, 30);

        container.add(loginButton);
        createAccountButton = new JButton("Créer compte");
        createAccountButton.setBounds(140, 170, 120, 30);
        container.add(createAccountButton);

        setVisible(true);
    }

    /* getters / setters */

    public Container getContainer() {
        return container;
    }

    public void setContainer(Container container) {
        this.container = container;
    }

    public JLabel getUserLabel() {
        return userLabel;
    }

    public void setUserLabel(JLabel userLabel) {
        this.userLabel = userLabel;
    }

    public JLabel getPasswordLabel() {
        return passwordLabel;
    }

    public void setPasswordLabel(JLabel passwordLabel) {
        this.passwordLabel = passwordLabel;
    }

    public JTextField getUserTextField() {
        return userTextField;
    }

    public void setUserTextField(JTextField userTextField) {
        this.userTextField = userTextField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public void setPasswordField(JPasswordField passwordField) {
        this.passwordField = passwordField;
    }

    public JButton getLoginButton() {
        return loginButton;
    }

    public void setLoginButton(JButton loginButton) {
        this.loginButton = loginButton;
    }

    public JButton getCreateAccountButton() {
        return createAccountButton;
    }

    public void setCreateAccountButton(JButton createAccountButton) {
        this.createAccountButton = createAccountButton;
    }
}

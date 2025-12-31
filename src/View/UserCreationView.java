package View;

import javax.swing.*;
import java.awt.*;

public class UserCreationView extends View {

    private JTextField emailField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField addressField;
    private JPasswordField passwordField;
    private JButton submitButton;
    private JButton backButton;

    public UserCreationView() {
    }

    @Override
    public void displayInterface() {
        setTitle("Creation d'un utilisateur");
        setBounds(500, 250, 400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Container container = getContentPane();
        container.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 0;
        container.add(new JLabel("Email:"), gbc);

        emailField = new JTextField(20);
        gbc.gridx = 1;
        container.add(emailField, gbc);

        // First Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        container.add(new JLabel("First Name:"), gbc);

        firstNameField = new JTextField(20);
        gbc.gridx = 1;
        container.add(firstNameField, gbc);

        // Last Name
        gbc.gridx = 0;
        gbc.gridy = 2;
        container.add(new JLabel("Last Name:"), gbc);

        lastNameField = new JTextField(20);
        gbc.gridx = 1;
        container.add(lastNameField, gbc);

        // Address
        gbc.gridx = 0;
        gbc.gridy = 3;
        container.add(new JLabel("Address:"), gbc);

        addressField = new JTextField(20);
        gbc.gridx = 1;
        container.add(addressField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 4;
        container.add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        container.add(passwordField, gbc);

        submitButton = new JButton("Submit");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE; // Reset fill for the button
        gbc.anchor = GridBagConstraints.CENTER;
        container.add(submitButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        container.add(submitButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        backButton = new JButton("\u2190"); // Unicode for left arrowbackButton.setFont(backButton.getFont().deriveFont(Font.BOLD, 12f)); // Set button font to bold and larger size
        backButton.setBackground(Color.WHITE);

        container.add(backButton, gbc);

        setVisible(true);
    }

    public String getEmail() {
        return emailField.getText();
    }

    public String getFirstName() {
        return firstNameField.getText();
    }

    public String getLastName() {
        return lastNameField.getText();
    }

    public String getAddress() {
        return addressField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public JButton getSubmitButton() {
        return submitButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void setBackButton(JButton backButton) {
        this.backButton = backButton;
    }

    public JTextField getEmailField() {
        return emailField;
    }

    public void setEmailField(JTextField emailField) {
        this.emailField = emailField;
    }

    public JTextField getFirstNameField() {
        return firstNameField;
    }

    public void setFirstNameField(JTextField firstNameField) {
        this.firstNameField = firstNameField;
    }

    public JTextField getLastNameField() {
        return lastNameField;
    }

    public void setLastNameField(JTextField lastNameField) {
        this.lastNameField = lastNameField;
    }

    public JTextField getAddressField() {
        return addressField;
    }

    public void setAddressField(JTextField addressField) {
        this.addressField = addressField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public void setPasswordField(JPasswordField passwordField) {
        this.passwordField = passwordField;
    }

    public void setSubmitButton(JButton submitButton) {
        this.submitButton = submitButton;
    }
}
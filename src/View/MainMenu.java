package View;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends View {
    JButton salesRoomButton = null;
    JButton myProductsButton = null;
    JButton logoutButton = null;

    public MainMenu() {
    }

    @Override
    public void displayInterface() {
        // Titre de la fenêtre
        setTitle("Menu Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null); // Centrer la fenêtre sur l'écran

        // Définir le layout manager
        setLayout(new BorderLayout());

        // Créer un panel pour le titre
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Baie électronique");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);

        // Ajouter le panel du titre au haut de la fenêtre
        add(titlePanel, BorderLayout.NORTH);

        // Créer un panel pour les boutons
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 0, 10)); // 3 lignes, 1 colonne, espacement vertical de 10 pixels

        // Créer les boutons
        salesRoomButton = new JButton("Salles de ventes");
        myProductsButton = new JButton("Mes produits");
        logoutButton = new JButton("x");
        logoutButton.setBackground(Color.RED);

        // Ajouter les boutons au panel des boutons
        buttonPanel.add(salesRoomButton);
        buttonPanel.add(myProductsButton);
        buttonPanel.add(logoutButton);

        // Centrer les boutons horizontalement
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(buttonPanel);

        // Ajouter le panel des boutons au centre de la fenêtre
        add(centerPanel, BorderLayout.CENTER);

        // Panel pour le bouton de déconnexion centré en bas
        JPanel bottomPanel = new JPanel(new GridBagLayout());
        bottomPanel.add(logoutButton); // Ajout du bouton de déconnexion

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 10, 0); // Ajoute une marge basse de 10 pixels
        gbc.anchor = GridBagConstraints.CENTER; // Centre horizontalement
        bottomPanel.add(logoutButton, gbc); // Ajoute le bouton au panel en utilisant les contraintes

        // Ajouter le panel en bas de la fenêtre
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public JButton getSalesRoomButton() {
       return this.salesRoomButton;
    }

    public void setSalesRoomButton(JButton salesRoomButton) {
        this.salesRoomButton = salesRoomButton;
    }

    public JButton getMyProductsButton() {
        return myProductsButton;
    }

    public void setMyProductsButton(JButton myProductsButton) {
        this.myProductsButton = myProductsButton;
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }

    public void setLogoutButton(JButton logoutButton) {
        this.logoutButton = logoutButton;
    }
}

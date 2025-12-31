package View;

import Model.CategorieProduit;
import Model.Produit;
import Utilities.InputValidator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ProductView extends View {

    private JTable productTable;
    private DefaultTableModel tableModel;
    private JTextField nameField;
    private JTextField costPriceField;
    private JTextField stockField;
    private JComboBox<String> categoryComboBox;
    private JButton addButton;
    private JButton backButton;
    private List<Produit> products;
    private List<CategorieProduit> categoriesProduits;


    public ProductView(List<CategorieProduit> productCategories, List<Produit> currentUserProduct) {
        this.categoriesProduits = productCategories;
        this.products = currentUserProduct;
    }

    @Override
    public void displayInterface() {
        setTitle("Mes produits");
        setBounds(500, 250, 600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        // Table for displaying products
        tableModel = new DefaultTableModel(new Object[]{"Nom", "Stock"}, 0);
        productTable = new JTable(tableModel);
        productTable.getTableHeader().setReorderingAllowed(false); //empeche le fait de deplacer des colonnes
        JScrollPane scrollPane = new JScrollPane(productTable);

        for(Produit p : this.products) {
            //System.out.println(p);
            tableModel.addRow(new Object[]{p.getNomProduit(), p.getStock()});
        }

        // Form for adding new products
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name field
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Nom :"), gbc);

        nameField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        // Cost Price field
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Prix revient:"), gbc);

        costPriceField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(costPriceField, gbc);

        // Stock field
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Stock:"), gbc);

        stockField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(stockField, gbc);

        // Category field
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Categorie:"), gbc);

        String[] categoryNames = new String[this.categoriesProduits.size()];

        // Parcourir la liste des catégories pour obtenir les noms
        for (int i = 0; i < this.categoriesProduits.size(); i++) {
            categoryNames[i] = categoriesProduits.get(i).getNomCategorie();
        }
        categoryComboBox = new JComboBox<>(categoryNames);
        gbc.gridx = 1;
        formPanel.add(categoryComboBox, gbc);

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Ajouter un produit");
        backButton = new JButton("\u2190"); // Unicode for left arrowbackButton.setFont(backButton.getFont().deriveFont(Font.BOLD, 12f)); // Set button font to bold and larger size
        backButton.setBackground(Color.WHITE);
        buttonPanel.add(addButton);
        buttonPanel.add(backButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        container.add(scrollPane, BorderLayout.CENTER);
        container.add(formPanel, BorderLayout.SOUTH);

        container.add(scrollPane, BorderLayout.CENTER);
        container.add(formPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
    /* getters / setters */

    public JButton getBackButton() {
        return backButton;
    }

    public void setBackButton(JButton backButton) {
        this.backButton = backButton;
    }

    public JTable getProductTable() {
        return productTable;
    }

    public void setProductTable(JTable productTable) {
        this.productTable = productTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public void setNameField(JTextField nameField) {
        this.nameField = nameField;
    }

    public JTextField getCostPriceField() {
        return costPriceField;
    }

    public void setCostPriceField(JTextField costPriceField) {
        this.costPriceField = costPriceField;
    }

    public JTextField getStockField() {
        return stockField;
    }

    public void setStockField(JTextField stockField) {
        this.stockField = stockField;
    }

    public JComboBox<String> getCategoryComboBox() {
        return categoryComboBox;
    }

    public void setCategoryComboBox(JComboBox<String> categoryComboBox) {
        this.categoryComboBox = categoryComboBox;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public void setAddButton(JButton addButton) {
        this.addButton = addButton;
    }

    public List<Produit> getProducts() {
        return products;
    }

    public void setProducts(List<Produit> products) {
        this.products = products;
    }
}
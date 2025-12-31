package View;

import Model.Produit;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;


public class ProductDetailsView extends View {
    private String owner;
    private Produit product;
    private String productName;
    private int productStock;
    private String productCategory;
    private String productDescription;
    private Map<String, String> productCharacteristics;
    private JPanel productNamePanel;
    private JSeparator separator1;
    private JPanel productStockPanel;
    private JSeparator separator2;
    private JPanel productCategoryPanel;
    private JTextArea descriptionArea;
    private JScrollPane descriptionScrollPane;
    private JPanel descriptionPanel;
    private JPanel characteristicsTitlePanel;
    private JPanel characteristicsPanel;
    private JPanel addCharacteristicPanel;
    private JButton backButton;
    private Produit selectedProduct;
    private JButton deleteProductButton;
    private JButton addButton;
    private DefaultTableModel tableModel;
    private JTextField characteristicNameField;
    private JTextField characteristicValueField;
    private JButton  updateStockButton;
    private JTextField stockField;
    private JPanel priceCostPanel;
    private JLabel costPriceLabel;
    private JTextField priceCostField;
    private JButton updateCostPriceButton;


    public ProductDetailsView(String productName, int productStock, String productCategory, String productDescription, Map<String, String> productCharacteristics, Produit selectedProduct) {
        this.owner = productName;
        this.productName = productName;
        this.productStock = productStock;
        this.productCategory = productCategory;
        this.productDescription = productDescription;
        this.productCharacteristics = productCharacteristics;

        //this.productCharacteristics.clear();

        this.selectedProduct = selectedProduct;
    }

    @Override
    public void displayInterface() {
        setTitle("Product Details");
        setBounds(500, 250, 600, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        Container container = getContentPane();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));

        productNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        separator1 = new JSeparator(SwingConstants.HORIZONTAL);
        productStockPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        separator2 = new JSeparator(SwingConstants.HORIZONTAL);
        productCategoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        descriptionArea = new JTextArea(productDescription);
        descriptionScrollPane = new JScrollPane(descriptionArea);
        descriptionPanel = new JPanel(new BorderLayout());
        characteristicsTitlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        characteristicsPanel = new JPanel(new BorderLayout());
        addCharacteristicPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel nameLabel = new JLabel("Nom produit : " + this.selectedProduct.getNomProduit());
        productNamePanel.add(nameLabel);
        productNamePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        container.add(productNamePanel);
        container.add(separator1);
        container.add(Box.createVerticalStrut(5));

        JLabel stockLabel = new JLabel("Stock: ");
        productStockPanel.add(stockLabel);

        stockField = new JTextField(5);

        stockField.setPreferredSize(new Dimension(150, 28));

        stockField.setText(Integer.toString(selectedProduct.getStock()));
        productStockPanel.add(stockField);
        updateStockButton = new JButton("mettre à jour");
        productStockPanel.add(updateStockButton);

        productStockPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        container.add(productStockPanel);
        container.add(separator2);
        container.add(Box.createVerticalStrut(5));



        JLabel categoryLabel = new JLabel("Categorie: " + this.selectedProduct.getCategorie());
        productCategoryPanel.add(categoryLabel);
        productCategoryPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        container.add(productCategoryPanel);

        descriptionArea.setEditable(false);
        descriptionScrollPane.setPreferredSize(new Dimension(580, 40));
        descriptionPanel.add(descriptionScrollPane, BorderLayout.CENTER);
        descriptionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        container.add(descriptionPanel);

        priceCostPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        priceCostPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        costPriceLabel = new JLabel("Prix de revient (€) : ");
        priceCostPanel.add(costPriceLabel);
        priceCostField = new JTextField(5);
        priceCostField.setText(
                Double.toString(selectedProduct.getPrixRevient())
        );
        priceCostField.setPreferredSize(new Dimension(150, 28));
        priceCostPanel.add(priceCostField);
        updateCostPriceButton = new JButton("mettre à jour");
        priceCostPanel.add(updateCostPriceButton);
        container.add(priceCostPanel);
        container.add(separator2);

        JLabel characteristicsTitleLabel = new JLabel("Caracteriques:");
        characteristicsTitlePanel.add(characteristicsTitleLabel);
        characteristicsTitlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        container.add(characteristicsTitlePanel);

        String[] columnNames = {"caracteristique", "Valeur"};
        String[][] data = new String[productCharacteristics.size()][2];
        int row = 0;
        for (Map.Entry<String, String> entry : productCharacteristics.entrySet()) {
            data[row][0] = entry.getKey();
            data[row][1] = entry.getValue();
            row++;
        }

        // Convertir en DefaultTableModel
        tableModel = new DefaultTableModel(data, columnNames);
        // Créer le JTable avec le DefaultTableModel
        JTable characteristicsTable = new JTable(tableModel);

        characteristicsTable.getTableHeader().setReorderingAllowed(false);
        //JTable characteristicsTable = new JTable(data, columnNames);

        // Ajouter une ligne dans le modèle de table

        characteristicsTable.setEnabled(false);
        JScrollPane characteristicsScrollPane = new JScrollPane(characteristicsTable);
        characteristicsScrollPane.setPreferredSize(new Dimension(580, 90));
        characteristicsPanel.add(characteristicsScrollPane, BorderLayout.CENTER);
        characteristicsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        container.add(characteristicsPanel);

        backButton = new JButton("\u2190");
        backButton.setBackground(Color.WHITE);
        addCharacteristicPanel.add(backButton);

        characteristicNameField = new JTextField(10);
        characteristicNameField.setPreferredSize(new Dimension(150, 28));
        characteristicValueField = new JTextField(10);
        characteristicValueField.setPreferredSize(new Dimension(150, 28));

        addButton = new JButton("+");

        //addButton.setPreferredSize(new Dimension(25, 25));

        addCharacteristicPanel.add(new JLabel("Nouvelle caractéristique :"));
        addCharacteristicPanel.add(characteristicNameField);
        addCharacteristicPanel.add(new JLabel("Valeur:"));
        addCharacteristicPanel.add(characteristicValueField);
        addCharacteristicPanel.add(addButton);
        //addCharacteristicPanel.add(new JButton("delete"));
        addCharacteristicPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        container.add(addCharacteristicPanel);

        JPanel test = new JPanel(new FlowLayout(FlowLayout.CENTER));
        deleteProductButton = new JButton("Supprimer");
        deleteProductButton.setBackground(Color.RED);
        test.add(deleteProductButton);
        container.add(test);

        setVisible(true);
    }

    public JPanel getPriceCostPanel() {
        return priceCostPanel;
    }

    public void setPriceCostPanel(JPanel priceCostPanel) {
        this.priceCostPanel = priceCostPanel;
    }

    public JLabel getCostPriceLabel() {
        return costPriceLabel;
    }

    public void setCostPriceLabel(JLabel costPriceLabel) {
        this.costPriceLabel = costPriceLabel;
    }

    public JTextField getPriceCostField() {
        return priceCostField;
    }

    public void setPriceCostField(JTextField priceCostField) {
        this.priceCostField = priceCostField;
    }

    public JButton getUpdateCostPriceButton() {
        return updateCostPriceButton;
    }

    public void setUpdateCostPriceButton(JButton updateCostPriceButton) {
        this.updateCostPriceButton = updateCostPriceButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void setBackButton(JButton backButton) {
        this.backButton = backButton;
    }

    public JButton getDeleteProductButton() {
        return deleteProductButton;
    }

    public void setDeleteProductButton(JButton deleteProductButton) {
        this.deleteProductButton = deleteProductButton;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public void setAddButton(JButton addButton) {
        this.addButton = addButton;
    }

    public Produit getSelectedProduct() {
        return selectedProduct;
    }

    public void setSelectedProduct(Produit selectedProduct) {
        this.selectedProduct = selectedProduct;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public JTextField getCharacteristicNameField() {
        return characteristicNameField;
    }

    public void setCharacteristicNameField(JTextField characteristicNameField) {
        this.characteristicNameField = characteristicNameField;
    }

    public JTextField getCharacteristicValueField() {
        return characteristicValueField;
    }

    public void setCharacteristicValueField(JTextField characteristicValueField) {
        this.characteristicValueField = characteristicValueField;
    }

    public JButton getUpdateStockButton() {
        return updateStockButton;
    }

    public void setUpdateStockButton(JButton updateStockButton) {
        this.updateStockButton = updateStockButton;
    }

    public JTextField getStockField() {
        return stockField;
    }

    public void setStockField(JTextField stockField) {
        this.stockField = stockField;
    }
}

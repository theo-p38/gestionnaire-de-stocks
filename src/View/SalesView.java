package View;

import Model.AppDataSingleton;
import Model.CategorieProduit;
import Model.DAO.ProduitDAO;
import Model.DAO.VenteDAO;
import Model.Produit;
import Model.Vente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class SalesView extends View {
    private JTable salesTable;
    private DefaultTableModel tableModel;
    private JButton createSaleButton;
    private JButton backButton;
    private List<Vente> sales;
    private List<Produit> produits;

    public SalesView() {}

    public SalesView(List<Vente> sales, List<Produit> produits) {
        this.sales = sales;
        this.produits = produits;
    }

    @Override
    public void displayInterface() {
        setTitle("Liste des ventes");
        setBounds(500, 250, 600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        // Table for displaying sales rooms
        tableModel = new DefaultTableModel(new Object[]{"Produit", "Stock en vente", "propriétaire"}, 0);
        salesTable = new JTable(tableModel);
        salesTable.getTableHeader().setReorderingAllowed(false); // Disable column reordering
        JScrollPane scrollPane = new JScrollPane(salesTable);

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        createSaleButton = new JButton("Créer une vente");
        backButton = new JButton("Retour");

        buttonPanel.add(createSaleButton);
        buttonPanel.add(backButton);

        container.add(scrollPane, BorderLayout.CENTER);
        container.add(buttonPanel, BorderLayout.SOUTH);

        // Add button action listeners
        createSaleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createSale();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Logic to go back to the previous screen
                //System.out.println("Retour button clicked");
            }
        });

        if (this.sales != null) {
            for (Vente sale : sales) {
                tableModel.addRow(new Object[]{
                        new ProduitDAO().find(sale.getProduit()).getNomProduit(), sale.getStockVendu(), sale.getUtilisateur()});
            }
        } else {
            this.sales= new ArrayList<>();
        }

        salesTable.setModel(tableModel);

        setVisible(true);
    }

    private void createSale() {
        // Logic to create a new sales room
        JTextField stockField = new JTextField();
        String[] categoryNames = new String[this.produits.size()];

        for (int i = 0; i < this.produits.size(); i++) {
            categoryNames[i] = produits.get(i).getNomProduit();
        }

        JComboBox<String> categoryComboBox = new JComboBox<>(categoryNames);
        Object[] message = {
                "stock:", stockField,
                "Produit:", categoryComboBox,
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Créer une vente", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String stock = stockField.getText();
            String productAlias = (String) categoryComboBox.getSelectedItem();

            int s = Integer.parseInt(stock);

            Vente newSale = new Vente(
                    AppDataSingleton.getInstance().getCurrentRoom().getIdSalle(),
                    new ProduitDAO().getProductFromProductAlias(productAlias,
                        AppDataSingleton.getInstance().getCurrentUser().getMail()
                    ).getIdProduit(),
                    10,
                    AppDataSingleton.getInstance().getCurrentUser().getMail(),
                    s
            );

            //SalleDeVente newRoom = new SalleDeVente(salleName, categorie);
            sales.add(newSale);

            new VenteDAO().create(newSale);

           tableModel.addRow(new Object[]{new ProduitDAO().find(newSale.getProduit()).getNomProduit(), newSale.getStockVendu(), newSale.getUtilisateur()});
        }
    }

    private void showPopup(String salleName) {
        JOptionPane.showMessageDialog(this, "Salle: " + salleName, "Détails de la salle", JOptionPane.INFORMATION_MESSAGE);
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void setCategories(List<Produit> categories) {
        this.produits = produits;
    }

    public List<Vente> getSales() {
        return sales;
    }

    public void setRooms(List<Vente> sales) {
        this.sales = sales;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public JTable getSalesTable() {
        return salesTable;
    }

    public void setSalesTable(JTable salesTable) {
        this.salesTable = salesTable;
    }

    public JButton getCreateSaleButton() {
        return createSaleButton;
    }

    public void setCreateSaleButton(JButton createSaleButton) {
        this.createSaleButton = createSaleButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void setBackButton(JButton backButton) {
        this.backButton = backButton;
    }
}
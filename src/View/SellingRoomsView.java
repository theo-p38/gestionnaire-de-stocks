package View;

import Model.CategorieProduit;
import Model.DAO.SalleDeVenteDAO;
import Model.SalleDeVente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class SellingRoomsView extends View {
    private JTable salleTable;
    private DefaultTableModel tableModel;
    private JButton createSalleButton;
    private JButton backButton;
    private List<SalleDeVente> rooms;
    private List<CategorieProduit> categories;
    private JTextField nameField;
    private String[] categoryNames;
    JComboBox<String> categoryComboBox;

    public SellingRoomsView(
    ) {}

    public SellingRoomsView(List<SalleDeVente> salles, List<CategorieProduit> categories) {
        this.rooms = salles;
        this.categories = categories;

    }

    @Override
    public void displayInterface() {
        setTitle("Choisir une salle de vente");
        setBounds(500, 250, 600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        // Table for displaying sales rooms
        tableModel = new DefaultTableModel(new Object[]{"Nom", "Catégorie"}, 0);
        salleTable = new JTable(tableModel);
        salleTable.getTableHeader().setReorderingAllowed(false); // Disable column reordering
        JScrollPane scrollPane = new JScrollPane(salleTable);

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        createSalleButton = new JButton("Créer une salle");
        backButton = new JButton("Retour");

        buttonPanel.add(createSalleButton);
        buttonPanel.add(backButton);

        container.add(scrollPane, BorderLayout.CENTER);
        container.add(buttonPanel, BorderLayout.SOUTH);


        for (SalleDeVente room : rooms) {
            tableModel.addRow(new Object[]{room.getNomSalle(), room.getCategorie()});
        }

        salleTable.setModel(tableModel);

        setVisible(true);
    }

    private void showPopup(String salleName) {
        JOptionPane.showMessageDialog(this, "Salle: " + salleName, "Détails de la salle", JOptionPane.INFORMATION_MESSAGE);
    }

    public List<CategorieProduit> getCategories() {
        return categories;
    }

    public void setCategories(List<CategorieProduit> categories) {
        this.categories = categories;
    }

    public List<SalleDeVente> getRooms() {
        return rooms;
    }

    public void setRooms(List<SalleDeVente> rooms) {
        this.rooms = rooms;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public JTable getSalleTable() {
        return salleTable;
    }

    public void setSalleTable(JTable salleTable) {
        this.salleTable = salleTable;
    }

    public JButton getCreateSalleButton() {
        return createSalleButton;
    }

    public void setCreateSalleButton(JButton createSalleButton) {
        this.createSalleButton = createSalleButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void setBackButton(JButton backButton) {
        this.backButton = backButton;
    }

    public String[] getCategoryNames() {
        return categoryNames;
    }

    public void setCategoryNames(String[] categoryNames) {
        this.categoryNames = categoryNames;
    }

    public JComboBox<String> getCategoryComboBox() {
        return categoryComboBox;
    }

    public void setCategoryComboBox(JComboBox<String> categoryComboBox) {
        this.categoryComboBox = categoryComboBox;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public void setNameField(JTextField nameField) {
        this.nameField = nameField;
    }
}
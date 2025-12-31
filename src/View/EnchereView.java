package View;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EnchereView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField prixField;
    private JTextField emailField;

    public EnchereView() {
        setTitle("Liste d'enchères");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tableModel = new DefaultTableModel(new Object[]{"Prix proposé", "Heure de soumission", "Email"}, 0);
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(3, 2));

        formPanel.add(new JLabel("Prix proposé:"));
        prixField = new JTextField();
        formPanel.add(prixField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        JButton addButton = new JButton("Soumettre l'enchère");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addEnchere();
            }
        });

        formPanel.add(addButton);

        add(scrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.SOUTH);
    }

    private void addEnchere() {
        String prixPropose = prixField.getText();
        String email = emailField.getText();

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String heureSoumission = now.format(formatter);

        tableModel.addRow(new Object[]{prixPropose, heureSoumission, email});

        prixField.setText("");
        emailField.setText("");

        setVisible(true);
    }
}

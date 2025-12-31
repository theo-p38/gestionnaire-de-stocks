package Controller;

import Model.DAO.ProduitDAO;
import Model.DAO.SalleDeVenteDAO;
import Model.DAO.VenteDAO;
import Model.Produit;
import Model.SalleDeVente;
import View.MainMenu;
import View.SalesView;
import View.SellingRoomsView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class SellingRoomsController extends Controller implements ActionListener {

    public SellingRoomsController(){}

    @Override
    public void launchView() {
        this.view.displayInterface();

        ((SellingRoomsView) this.view).getBackButton().addActionListener(this);
        ((SellingRoomsView) this.view).getCreateSalleButton().addActionListener(this);

        SellingRoomsView view = (SellingRoomsView) this.view;

        ((SellingRoomsView)this.view).getSalleTable().addMouseListener(
                new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        if (e.getClickCount() == 1 && ((SellingRoomsView)view).getSalleTable().getSelectedRow() != -1) {
                            int selectedRow = view.getSalleTable().getSelectedRow();
                            String salleName = (String) view.getTableModel().getValueAt(selectedRow, 0);

                            SalleDeVente currentRoom = new SalleDeVenteDAO().getSaleFromName(salleName);

                            globalModel.setCurrentRoom(currentRoom);

                            view.closeInterface();

                            AppControllerSingleton.getInstance().setAppController(new SalesController());
                            AppControllerSingleton.getInstance().getAppController().setView(new SalesView(
                                    new VenteDAO().getAllSalesForGivenRoom(
                                            globalModel.getCurrentRoom().getIdSalle()
                                    ),
                                    new ProduitDAO().getAllProductsForGivenCategory(
                                            globalModel.getCurrentUser().getMail(),
                                            globalModel.getCurrentRoom().getCategorie()
                                    )
                            ));
                            AppControllerSingleton.getInstance().getAppController().launchView();

                            //redirection ventes associées ici
                            //System.out.println(salleName);
                        }
                            //showPopup(salleName);
                        }
                    }
        );
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == ((SellingRoomsView)this.view).getBackButton()) {
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new MainMenuController());
            AppControllerSingleton.getInstance().getAppController().setView(new MainMenu());
            AppControllerSingleton.getInstance().getAppController().launchView();
        } else if (e.getSource() == ((SellingRoomsView)this.view).getCreateSalleButton()) {
            //((SellingRoomsView) this.view).createSalle();

            ((SellingRoomsView) this.view).setNameField(new JTextField());
            ((SellingRoomsView) this.view).setCategoryNames(new String[((SellingRoomsView) this.view).getCategories().size()]);


            for (int i = 0; i < ((SellingRoomsView) this.view).getCategories().size(); i++) {
                ((SellingRoomsView) this.view).getCategoryNames()[i] = ((SellingRoomsView) this.view).getCategories().get(i).getNomCategorie();
            }

            ((SellingRoomsView) this.view).setCategoryComboBox(
                    new JComboBox<>(((SellingRoomsView) this.view).getCategoryNames())
            );

            Object[] message = {
                    "Nom de la salle:", ((SellingRoomsView) this.view).getNameField(),
                    "Catégorie:", ((SellingRoomsView) this.view).getCategoryComboBox()
            };

            int option = JOptionPane.showConfirmDialog(this.view, message, "Créer une salle", JOptionPane.OK_CANCEL_OPTION);

             if (option == JOptionPane.OK_OPTION) {
            String salleName = ((SellingRoomsView) this.view).getNameField().getText();
            String categorie = (String) ((SellingRoomsView) this.view).getCategoryComboBox().getSelectedItem();
            if (!salleName.trim().isEmpty() && categorie != null) {
                SalleDeVente newRoom = new SalleDeVente(salleName, categorie);

                if (new SalleDeVenteDAO().create(newRoom) != null) {
                    ((SellingRoomsView) this.view).getRooms().add(newRoom);
                    ((SellingRoomsView) this.view).getTableModel().addRow(new Object[]{newRoom.getNomSalle(), newRoom.getCategorie()});
                    JOptionPane.showMessageDialog(null, "L'ajout de la nouvelle salle a bien été pris en comte");
                }else {
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Attention une salle possède déja ce nom, veuillez saisir un nom de salle différent de celui-ci.</html>");
                }
            } else {
                JOptionPane.showMessageDialog(this.view, "Le nom et la catégorie de la salle ne peuvent pas être vides.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
        }
    }
}
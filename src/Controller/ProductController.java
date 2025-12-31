package Controller;

import Model.CaracteristiquesInfos;
import Model.DAO.CaracteriqueInfosDAO;
import Model.DAO.CategorieProduitDAO;
import Model.DAO.ProduitDAO;
import Model.Produit;
import Model.Utilisateur;
import Utilities.InputValidator;
import View.MainMenu;
import View.ProductDetailsView;
import View.ProductView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductController extends Controller implements ActionListener {
    public ProductController() {}

    @Override
    public void launchView() {
        this.globalModel.updateCurrentUserProducts();
        //productTable.addMouseListener

        this.view.displayInterface();
        Utilisateur currentUser = this.globalModel.getCurrentUser();
        ProductView productView = (ProductView) this.view;

        productView.getBackButton().addActionListener(this);
        JTable productTable = ((ProductView)this.view).getProductTable();
        DefaultTableModel productTableModle = ((ProductView)this.view).getTableModel();
        ((ProductView)this.view).getAddButton().addActionListener(this);
        ((ProductView)this.view).getProductTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1 && productTable.getSelectedRow() != -1) {
                    int selectedRow = productTable.getSelectedRow();
                    String productName = (String) productTableModle.getValueAt(selectedRow, 0);

                    //lancer vu avec le produit
                    //JOptionPane.showMessageDialog(null, productName);


                    Produit selectedProduct = new ProduitDAO().getProductFromProductAlias(
                            productName,
                            currentUser.getMail()
                    );

                    HashMap<String, String> productDetails = new HashMap<>();

                    List<CaracteristiquesInfos> characteristics = new CaracteriqueInfosDAO().getAllCharesticsFromProductId(
                            selectedProduct.getIdProduit()
                    );


                    Map<String, String> productCharacteristics = new HashMap<String, String>();

                    for (CaracteristiquesInfos c : characteristics) {
                        productCharacteristics.put(
                                c.getCaracteristique(),
                                c.getValeur()
                        );
                    }

                    productView.closeInterface();
                    AppControllerSingleton.getInstance().setAppController(new ProductDetailsController());
                    AppControllerSingleton.getInstance().getAppController().setView(
                            new ProductDetailsView(
                                    productName,
                                    selectedProduct.getStock(),
                                    selectedProduct.getCategorie(),
                                    new CategorieProduitDAO().find(
                                            selectedProduct.getCategorie()
                                    ).getDescription(),
                                    productCharacteristics,
                                    selectedProduct
                            )
                    );

                    AppControllerSingleton.getInstance().getAppController().launchView();

                    //new ProductDetailsView(productName, productStock, productCategory, productDescription, productCharacteristics);

                }
            }
        });


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ProductView productView = (ProductView) view;

        if (e.getSource() == productView.getBackButton()) {
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new MainMenuController());
            AppControllerSingleton.getInstance().getAppController().setView(new MainMenu());
            AppControllerSingleton.getInstance().getAppController().launchView();
        }
        if (e.getSource() == productView.getAddButton()) {
            ProductView view = (ProductView) this.view;

            String name = view.getNameField().getText();
            int stock = 0;
            String category = (String) view.getCategoryComboBox().getSelectedItem();
            double costPrice = 0.0;

            try {
                costPrice = Double.parseDouble(view.getCostPriceField().getText());
                stock = Integer.parseInt(view.getStockField().getText());
            } catch (NumberFormatException err) {}


            if (!InputValidator.isAlphaNumericCharWord(name)) {
                JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Champ nom du produit incorrect. Les caractères autorisés sont A-za-z0-9</div></html>");
            } else if (!InputValidator.isValidPrixRevient(costPrice)) {
                JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Champ prix de revient incorrect. Saisir un nombre décimal supérieur à 1</div></html>");
            } else if (!InputValidator.isValidPrixRevient(stock)) {
                JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Champ stock incorrect. Saisir un entier supérieur à 1</div></html>");
            } else //OK
            {
                boolean checkuserOwnsProduct = new ProduitDAO().checkUserOwnsProduct(
                    name, this.globalModel.getCurrentUser().getMail()
                );


                if (checkuserOwnsProduct) //cas utitilisateur possede déja le produit : update du stock
                {
                    JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Attention, vous possédez déja ce produit. Veuillez consulter la fiche produit pour modifier les informations associées au produit en question.</html>");
                }else {//cas où l'utilisateur ne possède pas le produit
                    Produit product = new Produit(4, name, costPrice, stock, "T", "Multimedia");
                    //products.add(product);
                    view.getTableModel().addRow(new Object[]{product.getNomProduit(), product.getStock()});

                    Produit newProduct = new Produit(
                            name,
                            costPrice,
                            this.globalModel.getCurrentUser().getMail(),
                            category,
                            stock
                    );

                    new ProduitDAO().create(newProduct);
                    JOptionPane.showMessageDialog(null, "Votre produit a été ajouté avec succès");
                }

            }

            view.getNameField().setText("");
            view.getCostPriceField().setText("");
            view.getStockField().setText("");
            view.getCategoryComboBox().setSelectedIndex(0);
        }
    }
}

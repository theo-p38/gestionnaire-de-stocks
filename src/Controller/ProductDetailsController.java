package Controller;

import Model.CaracteristiquesInfos;
import Model.DAO.CaracteriqueInfosDAO;
import Model.DAO.ProduitDAO;
import Model.Produit;
import View.ProductDetailsView;
import View.ProductView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductDetailsController extends Controller implements ActionListener {
    public ProductDetailsController() {}

    @Override
    public void launchView() {

        this.view.displayInterface();

        ((ProductDetailsView)this.view).getAddButton().addActionListener(this);
        ((ProductDetailsView)this.view).getBackButton().addActionListener(this);
        ((ProductDetailsView)this.view).getDeleteProductButton().addActionListener(this);
        ((ProductDetailsView)this.view).getUpdateStockButton().addActionListener(this);
        ((ProductDetailsView)this.view).getUpdateCostPriceButton().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == ((ProductDetailsView)this.view).getBackButton()) {
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new ProductController());
            AppControllerSingleton.getInstance().getAppController().setView(new ProductView(
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().getCategorieProduits(),
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().getCurrentUserProducts()
            ));
            AppControllerSingleton.getInstance().getAppController().launchView();
        } else if (e.getSource() == ((ProductDetailsView)this.view).getDeleteProductButton()) {
            Produit productToDelete = ((ProductDetailsView)this.view).getSelectedProduct();

            new ProduitDAO().delete(productToDelete);
            JOptionPane.showMessageDialog(null, "Le produit " + productToDelete.getNomProduit() + " a bien été supprimé.");

            //retour liste des produits
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new ProductController());
            AppControllerSingleton.getInstance().getAppController().setView(new ProductView(
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().getCategorieProduits(),
                    AppControllerSingleton.getInstance().getAppController().getGlobalModel().getCurrentUserProducts()
            ));
            AppControllerSingleton.getInstance().getAppController().launchView();

        } else if(e.getSource() == ((ProductDetailsView)this.view).getAddButton()) {
             String key = ((ProductDetailsView)this.view).getCharacteristicNameField().getText();
             String value = ((ProductDetailsView)this.view).getCharacteristicValueField().getText();

             if (key.isEmpty()) {
                 JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Ajout d'une caractéristique. \nAttention, le champ 'Nouvelle caractéristique' ne peut pas être nul.</html>");
             } else if (value.isEmpty()) {
                 JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Ajout d'une caractéristique. \nAttention, le champ 'Valeur' ne peut pas être nul.</html>");
             } else {
                 Object[] newRow = {key, value};

                 ((ProductDetailsView)this.view).getTableModel().addRow(newRow);
                 ((ProductDetailsView)this.view).setTableModel(((ProductDetailsView)this.view).getTableModel());

                 new CaracteriqueInfosDAO().create(
                         new CaracteristiquesInfos(
                                 ((ProductDetailsView)this.view).getSelectedProduct().getIdProduit(),
                                 key,
                                 value
                         )
                 );

                 JOptionPane.showMessageDialog(null, "La nouvelle caractéristique a bien été ajouté au produit.");

             }
        } else if(e.getSource() == ((ProductDetailsView)this.view).getUpdateStockButton()) {
            int newStock = 0;
            try {
                newStock = Integer.parseInt(((ProductDetailsView)this.view).getStockField().getText());
            } catch (NumberFormatException err) {}

            if (newStock <= 0) {
                JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Attention, le stock du produit doit être un nombre supérieur à 0. Veuillez corriger la valeur saisie</html>");
            } else {
                Produit selectedProduct = ((ProductDetailsView)this.view).getSelectedProduct();

                selectedProduct.setStock(newStock);
                new ProduitDAO().update(selectedProduct);

                JOptionPane.showMessageDialog(null, "Le stock du produit a bien été mis à jour");

            }
        } else if(e.getSource() == ((ProductDetailsView)this.view).getUpdateCostPriceButton()) {
            double newPriceCost = 0.0d;
            try {
                newPriceCost = Double.parseDouble(((ProductDetailsView)this.view).getPriceCostField().getText());
            } catch (NumberFormatException err) {}

            if (newPriceCost <= 0.0d) {
                JOptionPane.showMessageDialog(null, "<html><div style='text-align: center; color: red;'>Attention, le prix de revient du produit doit être un nombre decimal supérieur à 0. Veuillez corriger la valeur saisie</html>");
            } else {
                Produit selectedProduct = ((ProductDetailsView)this.view).getSelectedProduct();

                selectedProduct.setPrixRevient(newPriceCost);
                new ProduitDAO().update(selectedProduct);

                JOptionPane.showMessageDialog(null, "Le prix de revient du produit a bien été mis à jour");

            }
        }
    }
}

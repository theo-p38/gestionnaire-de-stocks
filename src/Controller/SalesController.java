package Controller;

import View.MainMenu;
import View.SalesView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SalesController extends Controller implements ActionListener {
    @Override
    public void launchView() {
        this.view.displayInterface();

        //System.out.println(  this.globalModel.getCurrentRoom());

        ((SalesView)(this.view)).getBackButton().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == ((SalesView)(this.view)).getBackButton()) {
            this.view.closeInterface();
            AppControllerSingleton.getInstance().setAppController(new MainMenuController());
            AppControllerSingleton.getInstance().getAppController().setView(new MainMenu());
            AppControllerSingleton.getInstance().getAppController().launchView();
        }
    }
}

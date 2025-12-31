package Controller;

import Model.AppDataSingleton;
import Model.DataApp;
import Model.Produit;
import Model.Utilisateur;
import View.View;

import java.util.ArrayList;

public abstract class Controller {
    //protected DataApp model;
    protected AppDataSingleton globalModel;
    protected View view;

    public Controller( View view) {
        this.view = view;
        this.globalModel = AppDataSingleton.getInstance();
    }

    public Controller() {
        //this.model = new DataApp();
        this.globalModel = AppDataSingleton.getInstance();
    }

    public abstract void launchView();

    public View getView() {
        return view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public AppDataSingleton getModel() {
        return this.globalModel;
    }

    public AppDataSingleton getGlobalModel() {
        return globalModel;
    }

}

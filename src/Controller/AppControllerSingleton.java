package Controller;


import View.LoginPage;

public class AppControllerSingleton {
    private static AppControllerSingleton instance = null;
    private Controller appController;

    private AppControllerSingleton() {
        appController = new LoginPageController(); //controlleur par defaut
        appController.setView(new LoginPage()); //vue par defaut
    }

    public static synchronized AppControllerSingleton getInstance() {
        if (instance == null) {
            instance = new AppControllerSingleton();
        }
        return instance;
    }

    public Controller getAppController() {
        return appController;
    }

    public void setAppController(Controller appController) {
        this.appController = appController;
    }



}

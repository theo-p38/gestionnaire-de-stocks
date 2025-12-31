package View;

import javax.swing.*;

public abstract class View extends JFrame {
    public View() {}

    public abstract void displayInterface();
    public void closeInterface() {
        this.dispose(); //libere les ressources
    }
}

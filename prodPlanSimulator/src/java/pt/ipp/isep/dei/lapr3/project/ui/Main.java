package pt.ipp.isep.dei.lapr3.project.ui;


import pt.ipp.isep.dei.lapr3.project.ui.authorization.AuthenticationUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.SimulatorUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.menu.MainMenuUI;

/**
 * The type Main.
 */
public class Main {
    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {

        MainMenuUI mainMenuUI = new MainMenuUI();

        mainMenuUI.run();

    }
}

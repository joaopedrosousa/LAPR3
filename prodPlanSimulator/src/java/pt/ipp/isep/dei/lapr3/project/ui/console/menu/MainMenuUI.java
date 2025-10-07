package pt.ipp.isep.dei.lapr3.project.ui.console.menu;

import pt.ipp.isep.dei.lapr3.project.ui.authorization.AuthenticationUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.DevTeamUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Main menu ui.
 */
public class MainMenuUI implements Runnable {

    /**
     * Instantiates a new Main menu ui.
     */
    public MainMenuUI() {
    }

    public void run() {
        List<MenuItem> options = new ArrayList<>();
        options.add(new MenuItem("Do Login", new AuthenticationUI()));
        options.add(new MenuItem("Know the Development Team", new DevTeamUI()));

        int option;
        do {
            option = Utils.showAndSelectIndex(options, "\n\n--- MAIN MENU --------------------------");

            if (option >= 0 && option < options.size()) {
                options.get(option).run();
            } else if (option == -1) {
                System.out.println("Exiting the program...");
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        } while (option != -1);
    }
}

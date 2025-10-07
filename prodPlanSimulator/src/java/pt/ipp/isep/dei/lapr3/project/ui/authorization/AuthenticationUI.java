package pt.ipp.isep.dei.lapr3.project.ui.authorization;

import pt.ipp.isep.dei.lapr3.project.ui.console.menu.AdminUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.menu.ProductOwnerUI;
import pt.ipp.isep.dei.lapr3.project.ui.console.menu.ProductionManagerUI;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * The type Authentication ui.
 */
public class AuthenticationUI implements Runnable {

    private final Map<String, String> users;

    /**
     * Instantiates a new Authentication ui.
     */
    public AuthenticationUI() {
        users = new HashMap<>();
        users.put("admin", "admin123");
        users.put("po", "po123");
        users.put("ps", "ps123");
    }

    public void run() {
        String userId = doLogin();
        if (userId != null) {
            redirectToUserUI(userId);
        } else {
            System.out.println("Login failed. Please try again.");
        }
    }

    private String doLogin() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String userId = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (authenticate(userId, password)) {
            return userId;
        }
        return null;
    }

    private boolean authenticate(String userId, String password) {
        return users.containsKey(userId) && users.get(userId).equals(password);
    }

    private void redirectToUserUI(String userId) {
        switch (userId) {
            case "admin":
                new AdminUI().run();
                break;
            case "po":
                new ProductOwnerUI().run();
                break;
            case "ps":
                new ProductionManagerUI().run();
                break;
            default:
                System.out.println("No menu available for this user.");
        }
    }
}

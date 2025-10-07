package pt.ipp.isep.dei.lapr3.project.ui.console.menu;

import java.util.Objects;

/**
 * The type Menu item.
 */
public class MenuItem {
    private final String description;
    private final Runnable ui;

    /**
     * Instantiates a new Menu item.
     *
     * @param description the description
     * @param ui          the ui
     */
    public MenuItem(String description, Runnable ui) {

        if (Objects.isNull(ui)) {
            throw new IllegalArgumentException("MenuItem does not support a null UI.");
        }

        this.description = description;
        this.ui = ui;
    }

    /**
     * Run.
     */
    public void run() {
        this.ui.run();
    }

    /**
     * Has description boolean.
     *
     * @param description the description
     * @return the boolean
     */
    public boolean hasDescription(String description) {
        return this.description.equals(description);
    }

    public String toString() {
        return this.description;
    }
}

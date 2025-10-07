package pt.ipp.isep.dei.lapr3.project.domain;

/**
 * The type Component.
 */
public class Component {
    private int componentID;
    private String name;
    private int type;

    /**
     * Instantiates a new Component.
     *
     * @param componentID the component id
     * @param name        the name
     * @param type        the type
     */
// Construtor
    public Component(int componentID, String name, int type) {
        if (componentID <= 0) {
            throw new IllegalArgumentException("Component ID must be greater than zero.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (type <= 0) {
            throw new IllegalArgumentException("Type must be greater than zero.");
        }

        this.componentID = componentID;
        this.name = name;
        this.type = type;
    }

    /**
     * Gets component id.
     *
     * @return the component id
     */
    public int getComponentID() {
        return componentID;
    }

    /**
     * Sets component id.
     *
     * @param componentID the component id
     */
    public void setComponentID(int componentID) {
        if (componentID <= 0) {
            throw new IllegalArgumentException("Component ID must be greater than zero.");
        }
        this.componentID = componentID;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets name.
     *
     * @param name the name
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        this.name = name;
    }

    /**
     * Gets type.
     *
     * @return the type
     */
    public int getType() {
        return type;
    }

    /**
     * Sets type.
     *
     * @param type the type
     */
    public void setType(int type) {
        if (type <= 0) {
            throw new IllegalArgumentException("Type must be greater than zero.");
        }
        this.type = type;
    }



}

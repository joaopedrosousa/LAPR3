package pt.ipp.isep.dei.lapr3.project.domain;

import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.util.List;

/**
 * The type Product.
 */
public class Product extends Article {
    private String name;
    private String category;
    private String description;


    /**
     * Instantiates a new Product.
     *
     * @param itemId      the item id
     * @param priority    the priority
     * @param name        the name
     * @param category    the category
     * @param description the description
     * @param operations  the operations
     */
// Construtor
    public Product(int itemId, Priority priority, String name, String category, String description, List<String> operations) {
        super(itemId, priority, operations);
        setName(name);
        setCategory(category);
        setDescription(description);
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
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    /**
     * Gets category.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets category.
     *
     * @param category the category
     */
    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
        this.category = category;
    }

    /**
     * Gets description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets description.
     *
     * @param description the description
     */
    public void setDescription(String description) {
        if (description == null) {
            throw new IllegalArgumentException("Description cannot be null");
        }
        this.description = description;
    }

}

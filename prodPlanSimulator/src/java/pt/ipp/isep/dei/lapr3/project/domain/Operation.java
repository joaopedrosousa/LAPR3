package pt.ipp.isep.dei.lapr3.project.domain;

/**
 * The type Operation.
 */
public class Operation {
    private int operationID;
    private String type;
    private String description;
    private int fkBOMID;

    /**
     * Instantiates a new Operation.
     *
     * @param operationID the operation id
     * @param type        the type
     * @param description the description
     * @param fkBOMID     the fk bomid
     */
    public Operation(int operationID, String type, String description, int fkBOMID) {
        if (operationID <= 0) {
            throw new IllegalArgumentException("Operation ID must be greater than zero.");
        }
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Type cannot be null or empty.");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty.");
        }
        if (fkBOMID <= 0) {
            throw new IllegalArgumentException("BOM ID must be greater than zero.");
        }

        this.operationID = operationID;
        this.type = type;
        this.description = description;
        this.fkBOMID = fkBOMID;
    }

    /**
     * Instantiates a new Operation.
     *
     * @param operationID the operation id
     * @param description the description
     */
    public Operation(int operationID, String description) {
        if (operationID <= 0) {
            throw new IllegalArgumentException("Operation ID must be greater than zero.");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty.");
        }

        this.operationID = operationID;
        this.description = description;
    }

    /**
     * Gets operation id.
     *
     * @return the operation id
     */
    public int getOperationID() {
        return operationID;
    }


    /**
     * Sets operation id.
     *
     * @param operationID the operation id
     */
    public void setOperationID(int operationID) {
        if (operationID <= 0) {
            throw new IllegalArgumentException("Operation ID must be greater than zero.");
        }
        this.operationID = operationID;
    }

    /**
     * Gets type.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets type.
     *
     * @param type the type
     */
    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Type cannot be null or empty.");
        }
        this.type = type;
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
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty.");
        }
        this.description = description;
    }


}

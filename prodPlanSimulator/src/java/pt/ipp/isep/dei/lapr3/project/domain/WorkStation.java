package pt.ipp.isep.dei.lapr3.project.domain;

/**
 * The type Work station.
 */
public class WorkStation implements Comparable<WorkStation> {
    private String workstationID;
    private String operation;
    private int processingTime;
    private int availableAt;
    private int totalProductionTime = 0;

    /**
     * Instantiates a new Work station.
     *
     * @param name      the name
     * @param operation the operation
     * @param time      the time
     */
    public WorkStation(String name, String operation, int time) {
        this.workstationID = name;
        this.operation = String.valueOf(operation);
        this.processingTime = time;
        this.availableAt = 0;
    }

    /**
     * gets the time the workstation will be available
     *
     * @return the available time
     */
    public int getAvailableAt() {
        return availableAt;
    }

    /**
     * Processes the article.
     *
     * @param currentTime the current time
     */
    public void processArticle(int currentTime) {

        availableAt = currentTime + processingTime;

        totalProductionTime += processingTime;
    }

    /**
     * Is available boolean.
     *
     * @param currentTime the current time
     * @return the boolean
     */
    public boolean isAvailable(int currentTime) {
        return currentTime >= availableAt;
    }

    /**
     * Gets operation.
     *
     * @return the operation
     */
    public String getOperation() {
        return operation;
    }


    /**
     * Gets processing time.
     *
     * @return the processing time
     */
    public int getProcessingTime() {
        return processingTime;
    }


    /**
     * Gets total production time.
     *
     * @return the total production time
     */
    public int getTotalProductionTime() {
        return totalProductionTime;
    }

    /**
     * Gets workstation id.
     *
     * @return the workstation id
     */
    public String getWorkstationID() {
        return workstationID;
    }

    @Override
    public int compareTo(WorkStation other) {
        return Integer.compare(this.processingTime, other.processingTime);
    }
}
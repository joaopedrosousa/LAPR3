/**
 * The type Operation statistics.
 */
public class OperationStatistics {
    private int operationId;
    private double totalExecutionTime;
    private double totalWaitingTime;
    private int numberOfOperations;
    private double averageTime;

    /**
     * Calculate average time.
     */
    public void calculateAverageTime() {
        this.averageTime = (totalExecutionTime + totalWaitingTime) / numberOfOperations;
    }
}

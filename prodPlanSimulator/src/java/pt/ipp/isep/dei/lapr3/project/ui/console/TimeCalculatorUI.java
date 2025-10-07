package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.domain.TimeCalculator;
import pt.ipp.isep.dei.lapr3.project.domain.WorkStation;

import java.util.List;

/**
 * The type Time calculator ui.
 */
public class TimeCalculatorUI implements Runnable {

    private List<WorkStation> workstations;

    /**
     * Sets workstations.
     *
     * @param workstations the workstations
     */
    public void setWorkstations(List<WorkStation> workstations) {
        this.workstations = workstations;
    }

    @Override
    public void run() {
        if (workstations == null || workstations.isEmpty()) {
            System.out.println("Please read the CSV files first.");
            return;
        }

        TimeCalculator timeCalculator = new TimeCalculator(workstations);
        timeCalculator.printTotalOperationTimes();
    }
}

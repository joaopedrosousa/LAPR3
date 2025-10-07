package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.domain.CSVLoader;
import pt.ipp.isep.dei.lapr3.project.domain.TimePercentage;

/**
 * The type Time percentage ui.
 */
public class TimePercentageUI implements Runnable {

    private CSVLoader loader;

    /**
     * Sets loader.
     *
     * @param loader the loader
     */
    public void setLoader(CSVLoader loader) {
        this.loader = loader;
    }

    @Override
    public void run() {
        if (loader == null) {
            System.out.println("CSVLoader has not been set. Please read the CSV files first.");
            return;
        }

        TimePercentage timePercentage = new TimePercentage(loader);
        timePercentage.printWorkstationOperationTimesWithPercentages();
    }
}

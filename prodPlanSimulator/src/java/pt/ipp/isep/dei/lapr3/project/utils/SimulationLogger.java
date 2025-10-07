package pt.ipp.isep.dei.lapr3.project.utils;

import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * The type Simulation logger.
 */
public class SimulationLogger {
    private static final Logger LOGGER = Logger.getLogger(SimulationLogger.class.getName());

    /**
     * Log info.
     *
     * @param message the message
     */
    public static void logInfo(String message) {
        LOGGER.log(Level.INFO, message);
    }

    /**
     * Log error.
     *
     * @param message the message
     * @param thrown  the thrown
     */
    public static void logError(String message, Throwable thrown) {
        LOGGER.log(Level.SEVERE, message, thrown);
    }
}
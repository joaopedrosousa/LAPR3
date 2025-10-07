package pt.ipp.isep.dei.lapr3.project.database;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * The type Export Simulation Data.
 */
public class ProductionPlannerExporter {

    /**
     * Export simulation results to text file.
     */
    public static void exportSimulationResultsToTextFile() {
        String query = """
            SELECT Order_ID, FKStatusO_ID
            FROM "Order"
            """;
        String fileName = "production_planner_results.txt";

        try (Connection connection = DataBaseConnection.getConnection()) {

            if (connection != null && connection.isValid(5)) {
                System.out.println("Connection established successfully!");
            } else {
                System.out.println("Error connecting to the database!");
                return;
            }

            try (PreparedStatement preparedStatement = connection.prepareStatement(query);
                 ResultSet resultSet = preparedStatement.executeQuery();
                 FileWriter fileWriter = new FileWriter(fileName)) {

                // Initialize variables for processing results
                List<String> simulationResults = new ArrayList<>();

                // Process the result set
                while (resultSet.next()) {
                    int id = resultSet.getInt("Order_ID");
                    int statusNumber = resultSet.getInt("FKStatusO_ID");

                    // Convert status_number to ON, OP, or OFF
                    String status;
                    switch (statusNumber) {
                        case 1 -> status = "ON";
                        case 2 -> status = "OP";
                        case 3 -> status = "OFF";
                        default -> status = "UNKNOWN";
                    }

                    String record = "ID: " + id + ", Status: " + status;
                    simulationResults.add(record);
                }

                // Write data to file
                boolean hasData = false;
                for (String record : simulationResults) {
                    fileWriter.write(record);
                    fileWriter.write(System.lineSeparator());
                    hasData = true;
                }

                if (!hasData) {
                    System.out.println("No data found for simulation results.");
                } else {
                    System.out.println("Data exported successfully to " + fileName);
                }

            } catch (SQLException | IOException e) {
                System.err.println("Error exporting simulation results: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.err.println("Error establishing connection: " + e.getMessage());
        }
    }

    /**
     * The entry point of application.
     */
    public static void main() {
        exportSimulationResultsToTextFile();
    }
}

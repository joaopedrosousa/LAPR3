package pt.ipp.isep.dei.lapr3.project.database;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;

/**
 * Export workstation operation times with custom headers.
 */
public class ExportWorkstationTimes {

    /**
     * Export workstation data to a CSV file.
     */
    public static void exportWorkstationDataToCSV() {
        String query = """
            SELECT w.station_ID AS workstation,
                   ot.description AS name_oper,
                   ow.MaxExecTime AS time
            FROM Workstation w
            JOIN Operation_Workstation ow ON w.FKtype = ow.FKtype
            JOIN Operation_Type ot ON ow.FKOperationType_ID = ot.OperationType_ID
            """;

        String fileName = "workstation_operations.csv";

        try (Connection connection = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system",
                "root");
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery();
             FileWriter fileWriter = new FileWriter(fileName)) {

            fileWriter.append("workstation;name_oper;time\n");

            boolean hasData = false;

            // Escrever dados
            while (resultSet.next()) {
                fileWriter.append(resultSet.getString("workstation")).append(";")
                        .append(resultSet.getString("name_oper")).append(";")
                        .append(resultSet.getString("time")).append("\n");
                hasData = true;
            }

            if (!hasData) {
                System.out.println("No data found for workstation operations.");
            } else {
                System.out.println("Data exported successfully to " + fileName);
            }

        } catch (SQLException e) {
            System.err.println("Database connection or query error: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("File writing error: " + e.getMessage());
        }
    }

    /**
     * Main method to run the export.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        exportWorkstationDataToCSV();
    }
}

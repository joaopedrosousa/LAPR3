package pt.ipp.isep.dei.lapr3.project.database;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//GRANT SELECT ON SYSTEM.PRODUCT TO system;

/**
 * The type Export Data.
 */
public class ExportData {

    /**
     * Export items to csv.
     */
    public static void exportItemsToCSV() {
        String query = """
            SELECT Product_ID AS id_item, name AS item_name
            FROM Product
            UNION ALL
            SELECT RM_ID AS id_item, description AS item_name
            FROM Raw_Material
            """;
        String fileName = "items1.csv";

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

                fileWriter.append("id_item;item_name\n");

                boolean hasData = false;

                while (resultSet.next()) {
                    fileWriter.append(resultSet.getString("id_item")).append(";")
                            .append(resultSet.getString("item_name")).append("\n");
                    hasData = true;  // Dados encontrados
                }

                if (!hasData) {
                    System.out.println("No data found for items.");
                } else {
                    System.out.println("Data exported successfully to " + fileName);
                }
            } catch (SQLException | IOException e) {
                System.err.println("Error exporting items: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.err.println("Error establishing connection: " + e.getMessage());
        }
    }

    /**
     * Export operations to csv.
     */
    public static void exportOperationsToCSV() {
        String query = "SELECT operationTypeid AS op_id, description AS op_name FROM Operation_Type";
        String fileName = "operation1.csv";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery();
             FileWriter fileWriter = new FileWriter(fileName)) {

            fileWriter.append("op_id;op_name\n");

            boolean hasData = false;

            while (resultSet.next()) {
                fileWriter.append(resultSet.getInt("op_id") + ";")
                        .append(resultSet.getString("op_name")).append("\n");
                hasData = true;  // Data found
            }

            if (!hasData) {
                System.out.println("No data found for operations.");
            } else {
                System.out.println("Data exported successfully to " + fileName);
            }
        } catch (SQLException | IOException e) {
            System.err.println("Error exporting operations: " + e.getMessage());
        }
    }

    /**
     * Export boo to csv.
     */
    public static void exportBooToCSV() {
        String query = """
            SELECT o.Operation_id AS op_id,
                   o.FKProduct_ID AS product_id,
                   o.quantity AS op_quantity,
                   o.unit AS op_unit,
                   oi.FKpart_ID AS part_id,
                   oi.quantity AS part_quantity,
                   oi.unit AS part_unit
            FROM Operation o
            LEFT JOIN Op_Input oi ON o.Operation_id = oi.FKOperation__id
            """;

        String fileName = "boo1.csv";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery();
             FileWriter fileWriter = new FileWriter(fileName)) {

            // Escrever cabeçalho
            fileWriter.append("op_id;product_id;op_quantity;op_unit;part_id;part_quantity;part_unit\n");

            // Verificar se os dados foram encontrados
            boolean hasData = false;

            // Escrever as linhas de dados
            while (resultSet.next()) {
                fileWriter.append(resultSet.getInt("op_id") + ";")
                        .append(resultSet.getString("product_id") + ";")
                        .append(resultSet.getDouble("op_quantity") + ";")
                        .append(resultSet.getString("op_unit") + ";")
                        .append(resultSet.getString("part_id") != null ? resultSet.getString("part_id") : "").append(";")
                        .append(resultSet.getDouble("part_quantity") + ";")
                        .append(resultSet.getString("part_unit") != null ? resultSet.getString("part_unit") : "").append("\n");
                hasData = true;  // Dados encontrados
            }

            if (!hasData) {
                System.out.println("No data found for operations.");
            } else {
                System.out.println("Data exported successfully to " + fileName);
            }
        } catch (SQLException | IOException e) {
            System.err.println("Error exporting operation data: " + e.getMessage());
        }
    }


    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        exportItemsToCSV();
        exportOperationsToCSV();
        exportBooToCSV();
    }
}

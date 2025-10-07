package pt.ipp.isep.dei.lapr3.project.database;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * The type Export Orders Data.
 */
public class ExportOrdersData {

    /**
     * Export orders to csv.
     */
    public static void exportOrdersToCSV() {
        String query = """
            SELECT o.Order_ID AS order_id,
                   po.FKProduct_ID AS item_id,
                   o.FKStatusO_ID AS priority,
                   po.quantity AS qtd
            FROM "Order" o
            JOIN Product_Order po ON o.Order_ID = po.FKOrder_ID
            """;

        String fileName = "orders.csv";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery();
             FileWriter fileWriter = new FileWriter(fileName)) {

            // Escrever cabeçalho
            fileWriter.append("order_id,item_id,priority,qtd\n");

            // Verificar se os dados foram encontrados
            boolean hasData = false;

            // Escrever as linhas de dados
            while (resultSet.next()) {
                fileWriter.append(resultSet.getInt("order_id") + ",")
                        .append(resultSet.getString("item_id") + ",")
                        .append(resultSet.getInt("priority") + ",")
                        .append(resultSet.getInt("qtd") + "\n");
                hasData = true;  // Dados encontrados
            }

            if (!hasData) {
                System.out.println("No data found for orders.");
            } else {
                System.out.println("Data exported successfully to " + fileName);
            }
        } catch (SQLException | IOException e) {
            System.err.println("Error exporting orders: " + e.getMessage());
        }
    }

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        exportOrdersToCSV();
    }
}

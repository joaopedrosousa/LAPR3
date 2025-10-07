package pt.ipp.isep.dei.lapr3.project.database;

import oracle.jdbc.pool.OracleDataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


/**
 * The type Data base connection.
 */
public class DataBaseConnection {

    // JDBC connection details
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe"; 
    private static final String USER = "system"; 
    private static final String PASSWORD = "root"; 
    private String dsn;

    /**
     * Instantiates a new Data base connection.
     *
     * @param dsn the dsn
     */
    public DataBaseConnection(String dsn) {
        this.dsn = dsn;
    }

    /**
     * Establishes a database connection using OracleDataSource.
     *
     * @return a Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        // Create an OracleDataSource instance
        OracleDataSource dataSource = new OracleDataSource();

        // Set the connection properties
        dataSource.setURL(URL);
        dataSource.setUser(USER);
        dataSource.setPassword(PASSWORD);

        // Return the connection
        return dataSource.getConnection();
    }


    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
// Main method to test the connection
    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            System.out.println("Connection established successfully!");
        } catch (SQLException e) {
            System.err.println("Error connecting to the database: " + e.getMessage());
        }
    }

    /**
     * Update average time boolean.
     *
     * @param operationId the operation id
     * @param averageTime the average time
     * @return the boolean
     */
    public boolean updateAverageTime(int operationId, double averageTime) {
        String sql = "UPDATE operations SET average_time = ? WHERE operation_id = ?";
        try (Connection conn = DriverManager.getConnection("jdbc:odbc:" + dsn);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, averageTime);
            pstmt.setInt(2, operationId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

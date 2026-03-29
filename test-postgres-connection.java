import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestPostgresConnection {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/employee_task_db";
        String username = "postgres";
        String password = "postgres";
        
        try {
            System.out.println("Testing PostgreSQL connection...");
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("✅ PostgreSQL connection successful!");
            connection.close();
        } catch (SQLException e) {
            System.out.println("❌ PostgreSQL connection failed: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            
            if (e.getMessage().contains("Connection refused")) {
                System.out.println("💡 Solution: PostgreSQL server is not running");
                System.out.println("   - Start PostgreSQL service");
                System.out.println("   - Check if PostgreSQL is installed");
            } else if (e.getMessage().contains("database \"employee_task_db\" does not exist")) {
                System.out.println("💡 Solution: Database does not exist");
                System.out.println("   - Create database: CREATE DATABASE employee_task_db;");
            } else if (e.getMessage().contains("password authentication failed")) {
                System.out.println("💡 Solution: Authentication failed");
                System.out.println("   - Check username/password");
                System.out.println("   - Current: postgres/postgres");
            }
        }
    }
}

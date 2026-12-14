
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    public static Connection connect() {

        String url = "jdbc:sqlite:cars.db";

        try {
            Connection conn = DriverManager.getConnection(url);
            return conn;

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }

    public static void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS cars ("
                + "car_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "brand TEXT NOT NULL,"
                + "model TEXT NOT NULL,"
                + "year INTEGER NOT NULL,"
                + "price REAL NOT NULL,"
                + "fuel_type TEXT NOT NULL,"
                + "quantity INTEGER NOT NULL"
                + ");";

        try (Connection conn = connect()) {

            if (conn == null) {
                System.out.println("Cannot create table: database connection failed.");
                return;
            }

            try (Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
                System.out.println("Cars Table Created Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

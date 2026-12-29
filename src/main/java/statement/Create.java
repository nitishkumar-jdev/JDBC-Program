package statement;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.logging.Logger;

import static connectionProvider.ConnectionProvider.getConnection;

public class Create {

    private final static Logger logger = Logger.getLogger(Create.class.getName());

    public static void main(String[] args) {

        String sql = "CREATE TABLE village (v_name VARCHAR(20), V_leader VARCHAR(20) )";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.executeUpdate(sql);

            System.out.println("Table Created Successfully");


        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }
    }
}

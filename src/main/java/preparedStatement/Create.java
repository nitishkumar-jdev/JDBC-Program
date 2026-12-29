package preparedStatement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Logger;

public class Create {

    private static final Logger logger = Logger.getLogger(Create.class.getName());

    public static void main(String[] args) {

        String sql = "CREATE TABLE village(v_name VARCHAR(20), v_leader VARCHAR(20)";

        try (Connection connection = ConnectionProvider.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.executeUpdate();

            logger.info("Table Created Successfully");

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

    }
}

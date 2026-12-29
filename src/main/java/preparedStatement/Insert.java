package preparedStatement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.util.logging.Logger;

public class Insert {

    private static final Logger logger = Logger.getLogger(Insert.class.getName());

    public static void main(String[] args) {

        String sql = "INSERT INTO village VALUES(?,?)";

        try (Connection connection = ConnectionProvider.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1,"Baid");
            ps.executeUpdate("Nirmal Roy");
            logger.info("Data save to the DB Successfully");

        } catch (SQLException e) {
            logger.info(e.getMessage());
        }

    }
}

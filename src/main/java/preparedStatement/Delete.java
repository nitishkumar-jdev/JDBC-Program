package preparedStatement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.util.logging.Logger;

public class Delete {

    private static final Logger logger = Logger.getLogger(Delete.class.getName());

    public static void main(String[] args) {

        String sql = "DELETE FROM village WHERE v_name=?";

        try (Connection connection = ConnectionProvider.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1,"Baidi");
            ps.executeUpdate();

            logger.info("Drop Table data Successfully");

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }
    }
}

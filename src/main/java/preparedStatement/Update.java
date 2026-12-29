package preparedStatement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.logging.Logger;

public class Update {

    private static final Logger logger = Logger.getLogger(Update.class.getName());

    public static void main(String[] args) {

        String sql = "UPDATE VILLAGE set v_leader=? WHERE v_name=?";

        try (Connection connection = ConnectionProvider.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            int rowAffect = ps.executeUpdate();

            logger.info(rowAffect + " record(s) successfully updated!");

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }
    }
}

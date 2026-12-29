package statement;

import java.sql.*;
import java.util.logging.Logger;

import connectionProvider.ConnectionProvider;

public class Insert {

    private final static Logger logger = Logger.getLogger(Insert.class.getName());

    public static void main(String[] args) {

        String sql = String.format("INSERT INTO village VALUES('%s', '%s')", "Baidi", "Shatrahan Mukhiya");

        try (Connection connection = ConnectionProvider.getConnection();
             Statement statement = connection.createStatement()) {

            int rowAffect = statement.executeUpdate(sql);

            System.out.println(rowAffect > 0 ? "Data save to the Database" : "Data doesn't save to the Database" );

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

    }
}

package preparedStatement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

import java.util.logging.Logger;

public class Retrieve {

    private static final Logger logger = Logger.getLogger(Retrieve.class.getName());

    public static void main(String[] args) {
        String sql = "SELECT * FROM village";

        try (Connection connection = ConnectionProvider.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet resultSet = ps.executeQuery();

            while (resultSet.next()) {
                System.out.println("v_name: " + resultSet.getString("v_name"));
                System.out.println("v_leader: " + resultSet.getString("v_leader") + "\n");
            }

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }
    }
}

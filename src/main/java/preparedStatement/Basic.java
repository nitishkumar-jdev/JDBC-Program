package preparedStatement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.util.logging.Logger;

public class Basic {

    private static final Logger logger = Logger.getLogger(Basic.class.getName());

    public static void main(String[] args) {
        String sql = "";
//        use connection and preStmt inside try block, after uses it automatically close the connection
        try (Connection connection = ConnectionProvider.getConnection();
                PreparedStatement pstm = connection.prepareStatement(sql)) {

            // In PreparedStatement first we write sql and then create PreparedStatement

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

    }
}

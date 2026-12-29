package statement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

public class Update {
    private final static Logger logger = Logger.getLogger(Update.class.getName());

    public static void main(String[] args) {

        String sql = String.format("UPDATE village SET v_leader= '%s' WHERE v_name='%s'", "Nirmal Kumar Roy", "Eni");

        try (Connection connection = ConnectionProvider.getConnection();
             Statement statement = connection.createStatement()) {

            int rowAffect = statement.executeUpdate(sql);

            System.out.println(rowAffect > 0 ? "Update Table data Successfully" : "Something went Wrong!");

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }
    }
}

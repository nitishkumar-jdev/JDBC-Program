package statement;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

import connectionProvider.ConnectionProvider;

public class Basic {

    private static final Logger logger= Logger.getLogger(Basic.class.getName());

    public static void main(String[] args) {

        try{
            Connection connection= ConnectionProvider.getConnection();
            Statement statement= connection.createStatement();
            String sql= "";

        }catch(SQLException e){
            logger.severe(e.getMessage());
        }

    }
}

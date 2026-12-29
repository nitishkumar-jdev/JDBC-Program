package connectionProvider;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;


public class ConnectionProvider {

    private static final String url= "jdbc:mysql://127.0.0.1:3306/jdbc";
    private static final String userName= "root";
    private static final String password= "Nitish@04";

    private final static Logger logger= Logger.getLogger(ConnectionProvider.class.getName());

    static Connection connection= null;

    public static Connection getConnection(){
        try{
            connection= DriverManager.getConnection(url, userName, password);
        }catch(SQLException e){
            logger.severe(e.getMessage());
        }
        return connection;
    }
}

package statement;

import java.sql.*;
import java.util.logging.Logger;

import connectionProvider.ConnectionProvider;

public class Retrieve {
    private final static Logger logger= Logger.getLogger(Retrieve.class.getName());

    public static void main(String[] args) {
        String sql= "SELECT * FROM village";

        try(Connection connection= ConnectionProvider.getConnection();
            Statement statement= connection.createStatement()){

            ResultSet resultSet= statement.executeQuery(sql);

            while (resultSet.next()){
                System.out.println("Village Name: "+resultSet.getString("v_name"));
                System.out.println("Village Leader: "+resultSet.getString("v_leader")+"\n");
            }

        }catch(SQLException e){
            logger.severe(e.getMessage());
        }
    }
}

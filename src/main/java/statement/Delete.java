package statement;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

public class Delete {

    private final static Logger logger= Logger.getLogger(Delete.class.getName());

    public static void main(String[] args) {
        try(Connection connection= ConnectionProvider.getConnection();
            Statement statement= connection.createStatement()){

            String sql= String.format("DELETE FROM village WHERE v_name='%s'", "Baidi");

            int rowAffect= statement.executeUpdate(sql);
            if(rowAffect>0){
                System.out.println("Deleted Table data Successfully");
            }else{
                System.out.println("Something went Wrong!");
            }

        }catch(SQLException e){
            logger.severe(e.getMessage());
        }
    }
}

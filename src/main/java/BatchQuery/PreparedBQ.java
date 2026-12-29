package BatchQuery;

import connectionProvider.ConnectionProvider;

import java.sql.*;
import java.util.logging.Logger;

public class PreparedBQ {
    private final static Logger logger= Logger.getLogger(PreparedBQ.class.getName());

    public static void main(String[] args) {
        String sql= "INSERT INTO village(v_name, v_leader) VALUES(?, ?)";

        try(Connection connection= ConnectionProvider.getConnection();
            PreparedStatement ps= connection.prepareStatement(sql)){

            for(int i= 1; i<201; i++){

                ps.setString(1, "village_"+i);
                ps.setString(2, "leader_"+i);
                ps.addBatch();
            }

            ps.executeBatch();

            System.out.println("Batch Processing executed Successfully");
            System.out.println("Data save to the Database Successfully");

        }catch(SQLException e){
            logger.severe(e.getMessage());
        }

    }
}

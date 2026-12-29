package BatchQuery;

import connectionProvider.ConnectionProvider;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

public class StatementBQ {
    private final static Logger logger= Logger.getLogger(StatementBQ.class.getName());

    public static void main(String[] args) {

        try {
            Connection connection = ConnectionProvider.getConnection();
            Statement statement = connection.createStatement();

            StringBuilder sql = new StringBuilder();

            for (int i = 1; i < 201; i++) {

                sql.append("INSERT INTO village VALUES('village_")
                        .append(i) // " INSERT INTO village VALUES('village_1
                        .append("','Leader_") // " INSERT INTO village VALUES('village_1','Leader_
                        .append(i) // "INSERT INTO village VALUES('village_1', 'Leader_1
                        .append("')"); // "INSERT INTO village VALUES('village_1', 'Leader_1')"

                statement.addBatch(sql.toString());

                sql.setLength(0); // Set length 0
                // It saved memory space to create 200 different sql queries into memory
            }

            int[] rowAffect = statement.executeBatch();
            //Query will store in array if all queries will execute then value is 1 1 1 1...
            //Those queries will not executed store value in array 0

            int i = 0;
            while (i < 200) {
                if (rowAffect[i] == 0) {
                    System.out.println("Error in Batch Processing");
                    System.out.println("Error Position: " + (i + 1));
                }
                i++;
            }
            System.out.println("Batch Processing executed Successfully");
            System.out.println("Data save to the Database Successfully");

        } catch (SQLException e) {
            logger.severe(e.getMessage());
        }

    }
}

package libraryManagementSystem;

import java.sql.*;


public class DBConnector {

    private Connection connection;
    public DBConnector() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/labproject";
            String username = "root";
            String password = "Tejas@123";

            connection = DriverManager.getConnection(url, username, password);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection(){
        try {
             if(connection!=null || !connection.isClosed()){
                  connection.close();
             }
        }catch (SQLException e){
            e.printStackTrace();
        }

    }
}


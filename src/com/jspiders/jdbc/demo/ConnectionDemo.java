package com.jspiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDemo {
    public static void main(String[] args)
    {
        System.out.println("Program starts...");

        String dbUrl = "jdbc:mysql://localhost:3306/db1";
        String username = "root";
        String password = "Root";
        Connection connection = null;
        try
        {
            //establish the connection with DataBase
            connection =
                    DriverManager.getConnection(dbUrl,username,password);

            System.out.println("Datatbase connection successfull");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            System.out.println("Unable to connect to the DataBase");

        }
        finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("Program ends...");
    }
}
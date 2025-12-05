package com.jspiders.jdbc.demo;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertDemo {

    public static void main(String[] args)
    {
        System.out.println("Program starts...");

        String dbUrl = "jdbc:mysql://localhost:3306/db2";
        String username = "root";
        String password = "Root";

        String insertSql = "insert into db2.users values" +
                "(0,'DeleteUser','9347291464','pass789');";

        try
        {
            //establish the connection with DataBase
            Connection con =
                    DriverManager.getConnection(dbUrl,username,password);

            System.out.println("Connected to db2-db successfully");

            Statement stm1 = con.createStatement();
            //executeUpdate(String sql): executes DML staments and returns int
            int rowsAffected = stm1.executeUpdate(insertSql);
            System.out.println(rowsAffected+" row(s) added");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        System.out.println("Program ends...");

    }
}
package bank.management.system;

import java.io.*;
import java.sql.*;
import java.util.*;

public class db_Conn {

    Connection connection;

    Statement statement;

    public db_Conn() {
        try {
            Properties p = new Properties();
            p.load(new FileInputStream("config/dbinfo.properties"));

            String url = p.getProperty("url");
            String driver = p.getProperty("driver");

            Class.forName(driver);
            connection = DriverManager.getConnection(url, p);
            statement = connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

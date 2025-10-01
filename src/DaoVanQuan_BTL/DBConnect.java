/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DaoVanQuan_BTL;

import java.sql.*;

/**
 *
 * @author QUAN
 */
public class DBConnect {

    public static Connection GetConnection() {
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String dbname = "qlkhachsann";
            String url = "jdbc:mysql://localhost:3306/qlkhachsann";
            String use = "root";
            String pass = "";
            conn = DriverManager.getConnection(url, use, pass);
        } catch (ClassNotFoundException | SQLException  e ){
            e.printStackTrace();
            }
            return conn;
        }

    }

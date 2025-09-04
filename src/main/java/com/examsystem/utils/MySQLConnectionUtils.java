package com.examsystem.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;


public class MySQLConnectionUtils {
	 private static final String JDBC_URL = "jdbc:mysql://localhost:3306/examsystem?useSSL=false&serverTimezone=UTC";
	 private static final String JDBC_USER = "root";      // change to your MySQL username
	 private static final String JDBC_PASSWORD = "0000";  // change to your MySQL password
	 private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver"; // modern driver
	 public static CachedRowSet mySQLResult(String sql) {
	        Connection connection = null;
	        Statement statement = null;
	        ResultSet rs = null;
	        CachedRowSet rowSet = null;

	        try {
	            Class.forName(JDBC_DRIVER);
	            connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
	            statement = connection.createStatement();
	            rs = statement.executeQuery(sql);

	            
	            rowSet = RowSetProvider.newFactory().createCachedRowSet();
	            rowSet.populate(rs);

	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        } finally {
	            try {
	                if (rs != null) rs.close();
	                if (statement != null) statement.close();
	                if (connection != null) connection.close();
	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	        }
	        return rowSet;
	    }
	    public static Connection mySQLConnection() {
	        Connection connection = null;
	        try {
	            Class.forName(JDBC_DRIVER);
	            connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	        return connection;
	    }
}

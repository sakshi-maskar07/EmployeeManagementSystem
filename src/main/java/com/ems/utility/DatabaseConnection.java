package com.ems.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

	public static Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			connection = DriverManager.getConnection(DatabaseConfig.jdbcURL, DatabaseConfig.jdbcUsername,
					DatabaseConfig.jdbcPassword);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return connection;
	}

}

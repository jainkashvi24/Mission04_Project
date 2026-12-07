package in.co.rays.proj04.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.mchange.v2.c3p0.ComboPooledDataSource;

/*
Singleton Class
why - Because singleton class instance will create once in its lifetime and reuse that object when we need , without creating new.
Class who follow single design pattern follows 4 rules:
1.Create class final so that it will not inherit further
2.Create private static self Type variable
3.Create private default constructor so that no one can create instance of it from outside this class
4.Create private static getInstance() and return self type object and instance  */

public final class JDBCDataSource {

	private static JDBCDataSource jdbc = null;

	// It is java class from c3p0 library that manages a reusable pool(group) of db
	// connection and increase performance of application and prevent db overload
	private static ComboPooledDataSource cpds = null;
	private static ResourceBundle rb = ResourceBundle.getBundle("in.co.rays.proj04.bundle.system");

	private JDBCDataSource() {
		try {
			cpds = new ComboPooledDataSource();

			cpds.setDriverClass(rb.getString("driver"));
			cpds.setJdbcUrl(rb.getString("url"));
			cpds.setUser(rb.getString("username"));
			cpds.setPassword(rb.getString("password"));
			cpds.setMaxPoolSize(30);
			cpds.setMinPoolSize(5);
			cpds.setAcquireIncrement(5);
			cpds.setInitialPoolSize(5);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// JDBCDataSource class have private constructor so we cannot create instance
	// from outside we only have option from getInstance()
	// getInstance() provide jdbc connection if jdbc is null then return jdbc new
	// connection and if not null old jdbc connection return
	private static JDBCDataSource getInstance() {
		if (jdbc == null) {
			jdbc = new JDBCDataSource();
			return jdbc;
		}

		return jdbc;
	}

	// utility method-reusable helper method
	// own getConnection method who return connection object
	public static Connection getConnection() {
		try {
			// getInstance() return jdbc instance and cpds.getConnection() is from
			// javax.sql.DataSource interface who return connection object
			return getInstance().cpds.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void closeConnection(Connection conn) {

		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	public static void trnRollBack(Connection conn) {
		if (conn != null) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}

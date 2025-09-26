package domain;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectExample {

	public static void main(String[] args) {
		try {
			String url = "jdbc:mysql://localhost:3306/sample";
			String uname = "root";
			String password = "1234";
			Connection con = DriverManager.getConnection(url, uname, password);
			System.out.println("Connected");
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}

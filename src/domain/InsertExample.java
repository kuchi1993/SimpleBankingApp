package domain;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertExample {

	public static void main(String[] args) {
		try {
			String url = "jdbc:mysql://localhost:3306/sample";
			String uname = "root";
			String password = "1234";
			Connection con = DriverManager.getConnection(url, uname, password);
			System.out.println("Connected");
			String query = "INSERT INTO example VALUES (4, 'avinav',22, 'BLR', 'avinav@gmail.com');";
			Statement st = con.createStatement();
			int row = st.executeUpdate(query);
			System.out.println(row + "rows updated");
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}

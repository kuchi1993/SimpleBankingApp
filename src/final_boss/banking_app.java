package final_boss;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

class Customers{
	//Fields of data
	String name;
	String password;
	String address;
	String email;
	int phone;
	int balance;
	
	//Functions available
	
	//Deposit function
	public void Deposit(int m) {
		this.balance = this.balance + m;
		System.out.println("New balance is: " + this.balance);
	}
	
	//Withdrawal function
	public void Withdrawal(int m) {
		if (this.balance < m) {
			System.out.println("Insufficient funds!");
		}
		else {
			this.balance = this.balance - m;
			System.out.println("New balance is: " + this.balance);}
	}
	
	//Check balance function
	public void check_bal() {
		System.out.println("Current balance is: " + this.balance);
	}
	
	//Change password function
	public void change_password(String s) {
		if(s.equals(this.password)) {
			System.out.println("Cannot keep the same password");
		}else {
			this.password = s;
			System.out.println("Password changed successfully");
		}
	}
	
	//Edit profile functionality
	public void change_name(String s) {
		if(s.equals(this.name)) {
			System.out.println("Cannot keep the same name");
		}else {
			this.name = s;
			System.out.println("Name changed successfully");
		}
	}
	
	public void change_address(String s) {
		if(s.equals(this.address)) {
			System.out.println("Cannot keep the same address");
		}else {
			this.address = s;
			System.out.println("Address changed successfully");
		}
	}
	
	public void change_email(String s) {
		if(s.equals(this.email)) {
			System.out.println("Cannot keep the same email");
		}else {
			this.email = s;
			System.out.println("Email changed successfully");
		}
	}
	
	public void change_phone(int s) {
		if(s == this.phone) {
			System.out.println("Cannot keep the same phone number");
		}else {
			this.phone = s;
			System.out.println("Phone number changed successfully");
		}
	}
	
	//Exit function
	public void exit() {
		this.check_bal();
		System.out.println("Thank you for banking with us, " + this.name);
	}
}

public class banking_app {

	public static void main(String[] args) {
		
		//Create an instance to take data
		Customers c1 = new Customers();
		
		//Establish connection to database
		String url = "jdbc:mysql://localhost:3306/sample";
		String passkey = "1234";
		String uname = "root";
		try {
			Connection con = DriverManager.getConnection(url, uname, passkey);
			System.out.println("Connected to bank server");
			
			//Fetch details of user from database
			String feed_data = "SELECT * FROM bank_customers";
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(feed_data);
			while (rs.next()){
				c1.name = rs.getString(1);
				c1.password = rs.getString(2);
				c1.address = rs.getString(3);
				c1.email = rs.getString(4);
				c1.phone = rs.getInt(5);
				c1.balance = rs.getInt(6);
			}
			
			String oldName = c1.name;
			//Start user-end login
			System.out.println("Welcome to Vijay Mallya Bank");
			Scanner scanner = new Scanner(System.in);
			String username = "";
			String user_password = "";
			while (true) {
			    System.out.print("Enter your name: ");
			    username = scanner.nextLine();
			    System.out.print("Enter your password: ");
			    user_password = scanner.nextLine();
			    if (username.equals(c1.name) && user_password.equals(c1.password)) {
			        break;
			    }
			    System.out.println("Incorrect name or password, please try again.");
			}
			
			//Begin functionality
			while(true) {
				
				//Scanner variables
				int service_number = 0;
				int user_dep = 0;
				int user_wd = 0;
				int user_profile_idx = 0;
				int phn = 0;
				String entry = "";
				
				//Select service
				System.out.println("What service do you require:");
				System.out.println("1) Deposit");
				System.out.println("2) Withdrawal");
				System.out.println("3) Check balance");
				System.out.println("4) Edit profile");
				System.out.println("5) Change password");
				System.out.println("6) Exit Services");
				service_number = scanner.nextInt();
				
				//Switch case for each function
				switch(service_number) {
					case 1:{
						System.out.println("Enter the deposit amount: ");
						user_dep = scanner.nextInt();
						c1.Deposit(user_dep);
						break;
					}
					case 2:{
						System.out.println("Enter the withdrawal amount: ");
						user_wd = scanner.nextInt();
						c1.Withdrawal(user_wd);
						break;
					}
					case 3:{
						c1.check_bal();
						break;
					}
					case 4:{
						System.out.println("1) Name");
						System.out.println("2) Address");
						System.out.println("3) Email");
						System.out.println("4) Phone");
						user_profile_idx = scanner.nextInt();
						switch(user_profile_idx) {
						case 1:{
							System.out.println("Enter the new name: ");
							entry = scanner.nextLine();
							c1.change_name(entry);
							break;
						}
						case 2:{
							System.out.println("Enter the new address: ");
							entry = scanner.nextLine();
							c1.change_address(entry);
							break;
						}
						case 3:{
							System.out.println("Enter the new email: ");
							entry = scanner.nextLine();
							c1.change_email(entry);
							break;
						}
						case 4:{
							System.out.println("Enter the new name: ");
							phn = scanner.nextInt();
							c1.change_phone(phn);
							break;
						}
						default:
							System.out.println("Invalid service request!");
							break;
						}
					}
					case 5:{
						System.out.println("Enter new password: ");
						entry = scanner.nextLine();
						c1.change_password(entry);
						break;
					}
					case 6:{
						c1.exit();
						return;
					}
					default:
						System.out.println("Invalid service request!");
						break;
				}
				
				String update_data = "UPDATE bank_customers SET name=?, password=?, address=?, email=?, phone=?, balance=? WHERE name=?";
				PreparedStatement st1 = con.prepareStatement(update_data);
				st1.setString(1, c1.name);
				st1.setString(2, c1.password);
				st1.setString(3, c1.address);
				st1.setString(4, c1.email);
				st1.setInt(5, c1.phone);
				st1.setInt(6, c1.balance);
				st1.setString(7, oldName);

				int row = st1.executeUpdate();
				System.out.println(row + " rows updated");
			}
			//Feed all data back to the database
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}

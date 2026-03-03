package pack.FullStack.DB;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class MySQLConnection {
//  private static final Logger logger = LoggerFactory.getLogger(MySQLConnection.class);
//	URL
	final String url = "jdbc:mysql://localhost:3306/practice";
	final String username = "root";
	final String password = "shisha";
	
	/*
	 * Types of Statements:
	 * Normal Statement (createStatement())
	 * Prepared Statement
	 * Callable Statement (For Stored Procedure querying ({call procedure_name()})
	 */
	public static void main(String[] args) throws IOException, SQLException{
		MySQLConnection my = new MySQLConnection();
		my.connect();
//		my.insertDetails();
//		my.insertUsingPST();
		my.readDetails();

//		my.deteleDetails();
//		my.updateDetails();
		
//		my.sp();
	}
	
	void connect() throws IOException{
		try(PrintWriter pw = new PrintWriter("/home/pc/mysql8/data/error.log");){

//			Load the driver, this is not necessary, in latest version of JDBC the driver is loaded automatically.
			try { Class.forName("com.mysql.cj.jdbc.Driver"); }
			catch (ClassNotFoundException _){
				System.out.println("Driver not found");
				return;
			}
//			Establish Connection
			try (Connection con = DriverManager.getConnection(url, username, password);){
				System.out.println("Successfully Connected to MySQL Database\n");
			} catch (SQLException sql) {
				sql.printStackTrace(pw);
				System.out.println("Database Not Connected");
			}
		}
	}
	
	void readDetails() {
		try (Connection con = DriverManager.getConnection(url, username, password);){
			Statement stmt = con.createStatement();
			RetrievingDetails rd = new RetrievingDetails(stmt);
//			Calling method to retrieve details from database.
			rd.details();
		} catch (SQLException sql) {
			System.out.println("Database Not Connected");
			sql.printStackTrace();
		}
	}
	
	void insertDetails() {
		String name = "Keechack", type = "Part-time", category = "Senior";
		int id = 108;
		
		String query = "insert into customers values('" + name + "', " + id + ", '" + type + "', " + "'" + category + "')";
		try (Connection con = DriverManager.getConnection(url, username, password);){
			Statement stmt = con.createStatement();
			int rowCount = stmt.executeUpdate(query);
			System.out.println("Ouery OK " + rowCount + (rowCount == 1 ? " row" : " rows") + " affected");
		} 
		catch (SQLException sql) {
			System.out.println("Already exists !!");
//			sql.printStackTrace();
		}
	}
	
	void insertUsingPST() {

		String name = "Jaggu", type = "Regular", category = "Junior";
		int id = 107;
		
		String query = "insert into customers values(?, ?, ?, ?)";
		try (Connection con = DriverManager.getConnection(url, username, password);){
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, name); // 1 specifies which place and second specifies which object to set.
			pst.setInt(2, id);
			pst.setString(3, type);
			pst.setString(4, category);
			
			int rowCount = pst.executeUpdate(); // For commands which does return integer values.
			System.out.println("Ouery OK " + rowCount + (rowCount == 1 ? " row" : " rows") + " affected");
		} 
		catch (SQLException sql) {
			System.out.println("Ouery Error !!");
//			sql.printStackTrace();
		}
	}
	
	void updateDetails() {
		int id = 108;
		String query = "update customers set category = ? where id = " + id; // Using PreparedStatement
		try (Connection con = DriverManager.getConnection(url, username, password);){
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, "Senior");
			int rowCount = pst.executeUpdate();
			System.out.println("Ouery OK " + rowCount + (rowCount == 1 ? " row" : " rows") + " affected");
		} 
		catch (SQLException sql) {
			System.out.println("Query Error !!");
//			sql.printStackTrace();
		}
	}
	
	void deteleDetails() {
		int id = 107;
		
		String query = "delete from customers where id = " + id;
		try (Connection con = DriverManager.getConnection(url, username, password);){
			Statement stmt = con.createStatement();
			int rowCount = stmt.executeUpdate(query);
			System.out.println("Ouery OK " + rowCount + (rowCount == 1 ? " row" : " rows") + " affected");
		} 
		catch (SQLException sql) {
			System.out.println("Query Error !!");
//			sql.printStackTrace();
		}
	}
	
	void sp() {
		try (Connection con = DriverManager.getConnection(url, username, password);){
			CallableStatement cst = con.prepareCall("{call getCustomers()}");
			cst.executeQuery();
		} catch (SQLException sql) {
			System.out.println("Database Not Connected");
		}
	}
}
















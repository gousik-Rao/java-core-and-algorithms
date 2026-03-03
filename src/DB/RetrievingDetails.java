package pack.FullStack.DB;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RetrievingDetails {
	Statement stmt;
	
	public RetrievingDetails(Statement stmt) {
		this.stmt = stmt;
	}

	void details() throws SQLException{
		ResultSet rs = stmt.executeQuery("select * from customers");
		System.out.println("-----------------------------------------------------------------------------------");
		while(rs.next()) {
			System.out.println("Customer Name: " + rs.getString("name") +
								"\tID: " + rs.getInt("id") + 
								"\t Type: " + rs.getString("type") + 
								"\t Category: " + rs.getString("category"));
		}
		System.out.println("-----------------------------------------------------------------------------------");
	}
}

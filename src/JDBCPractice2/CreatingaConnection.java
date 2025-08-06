package JDBCPractice2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CreatingaConnection {
	public static void main (String[]args) throws SQLException {
		try {
//			Step 1: Download The Jar File
			
//			Step 2: Import the Jar File;
//			Step3:Register the Drivers;

			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Resistration has been Completed SUcessfullyy.......");
//			Step 4:Establish the Connection
			String url="jdbc:mysql://127.0.0.1:3306/School";
			String userName ="root";
			String password ="Harish@9010";
			Connection connect =DriverManager.getConnection(url,userName,password);
			System.out.println("The Connection has beeen Establisheed Sucessfullyyyy.... ");
//			Step 4:Create Statement
			Statement st=connect.createStatement();
		    String Query="create table teachers (id int ,Name varchar(30),Salary decimal)";
		    System.out.println("Statement Created Sucessfulll....");
		    int rs=st.executeUpdate(Query);
		    System.out.println(rs);
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

package Update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateTheDetails {
	public static void main (String[]args) throws SQLException {
	
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Registration has been Completed SUcessfully...");
			String url="jdbc:mysql://127.0.0.1:3306/school";
			String userName="root";
			String password="Harish@9010";
			
			Connection connect =DriverManager.getConnection(url,userName,password);
			System.out.println("Connection has been Established Sucessfullyy...");
			
			Statement st =connect.createStatement();
			String update =("insert into students values(1,'Harish',9098.9)");
			System.out.println("Statement Created Sucessfully....");
			int rs=st.executeUpdate(update);
			System.out.println(rs);
			System.out.println("The program has been sucessfully Completed With out having any Type of Errors");
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

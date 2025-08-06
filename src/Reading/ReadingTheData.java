package Reading;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ReadingTheData {
	public static void main (String[]args) throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("The Driver Has beeen Registered Sucessfull.....");
			
			String url="jdbc:mysql://127.0.0.1:3306/school";
			String userName="root";
			String password ="Harish@9010";
			
			Connection connect =DriverManager.getConnection(url,userName,password);
			System.out.println("Connection has been Craeted Sucessfully.....");
			
//			Step 3:Create Statement
			Statement st =connect.createStatement();
			String Sql_Query="select Id,Name,fees from students";
//			String insert_Query="insert into students values(5,'Luffy',8767.78)";
//			st.executeUpdate(insert_Query);
			ResultSet rs=st.executeQuery(Sql_Query);
			while (rs.next()) {
				String name=rs.getString("Name");
				String id=rs.getString("Id");
				String Fees=rs.getString("fees");
				
				System.out.println(id+" "+name+" "+Fees );
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

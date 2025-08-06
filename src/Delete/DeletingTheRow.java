package Delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DeletingTheRow {
	public static void main (String[]args) throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("The Registartion  has been Completed Sucessfull....");
			
			String url="jdbc:mysql://localhost:3306/school";
			String userName="root";
			String password="Harish@9010";
			Connection connect =DriverManager.getConnection(url,userName,password);
			System.out.println("Connection has beeen Created Sucessfull...");
			
			Statement st=connect.createStatement();
			String sql_query="select * from students";
			String query="delete  from students where id=1;";
			st.executeUpdate(query);
			System.out.println("Row deleted Sucesfully...");
			
			ResultSet rs =st.executeQuery(sql_query);
			while(rs.next()) {
				String Name =rs.getString("Name");
				int Id=rs.getInt("Id");
				double Fees =rs.getDouble("fees");
				
				System.out.println(Id+" "+Name+" "+Fees);
			}
			System.out.println(rs);
			System.out.println("Row Deleted Sucesssfulll");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

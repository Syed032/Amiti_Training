import java.sql.*;
public class CallableStatementDemo {
	public static void main(String[] args)throws Exception {
		String url="jdbc:mysql://localhost:3306/amiti_db";
		String username="root";
		String password="Zpqmrta_55";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url,username,password);
		
		CallableStatement cs1=con.prepareCall("{call getAllEmployee()}");
		
		ResultSet rs=cs1.executeQuery();
		
		while(rs.next())
		{
			System.out.println(rs.getInt("emp_id")+" "+rs.getString("emp_name")+" "+rs.getInt("salary")+" "+rs.getString("loc"));
			
		}
		rs.close();
	}

}

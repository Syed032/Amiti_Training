
import java.sql.*;

public class PreparedStatementDemo {
	public static void main(String[] args)throws Exception {
		String url="jdbc:mysql://localhost:3306/amiti_db";
		String username="root";
		String password="Zpqmrta_55";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url,username,password);
		
		PreparedStatement ps1=con.prepareStatement("insert into employee(emp_id,emp_name,salary,loc) values(?,?,?,?)");
		ps1.setInt(1, 105);
		ps1.setString(2, "Maaz");
		ps1.setInt(3, 9000);
		ps1.setString(4, "qaz");
		ps1.executeUpdate();
		
		PreparedStatement ps2=con.prepareStatement("select * from employee");
		ResultSet rs=ps2.executeQuery();
		while(rs.next())
		{
			System.out.println(rs.getInt("emp_id")+" "+rs.getString("emp_name")+" "+rs.getInt("salary")+" "+rs.getString("loc"));
		}
		
		PreparedStatement ps3=con.prepareStatement("update employee set loc=? where emp_id=?");
		ps3.setString(1, "mmmmmm");
		ps3.setInt(2, 104);
		ps3.executeUpdate();
		
		PreparedStatement ps4=con.prepareStatement("delete from employee where emp_id=?");
		ps4.setInt(1, 101);
		ps4.executeUpdate();
		
		con.close();
		
		
		
		
		
		
	}
}

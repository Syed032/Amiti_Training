import java.sql.*;

public class StatementDemo {
	public static void main(String[] args)throws Exception {
		String url="jdbc:mysql://localhost:3306/amiti_db";
		String username="root";
		String password="Zpqmrta_55";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,username,password);
		
		Statement st=con.createStatement();
		
//		st.executeUpdate("insert into employee(emp_id,emp_name,salary,loc) values(102,'Abdul',1000,'KGF')");
//		st.executeUpdate("insert into employee(emp_id,emp_name,salary,loc) values(103,'Rehman',4000,'Kolar')");
//		st.executeUpdate("insert into employee(emp_id,emp_name,salary,loc) values(104,'Neha',2000,'Chellur')");
		
		ResultSet rs=st.executeQuery("select * from employee");
		while(rs.next())
		{
			int eid=rs.getInt("emp_id");
			String ename=rs.getString("emp_name");
			int esal=rs.getInt("salary");
			String eloc=rs.getString("loc");
			
			System.out.println(eid+" "+ename+" "+esal+" "+eloc);
		}
		
		st.executeUpdate("update employee set loc='abcd' where emp_id=101");
		
		st.executeUpdate("delete from employee where emp_	id=102");
		
		con.close();
		
	}

}

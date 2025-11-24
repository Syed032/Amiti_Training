import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCdemo {
	public static void main(String[] args) throws Exception {
//		String url="jdbc://localhost:3306/amiti_db";
		String url = "jdbc:mysql://localhost:3306/amiti_db";

		String username="root";
		String password="Zpqmrta_55";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,username,password);
		Statement st=con.createStatement();
		ResultSet rs = st.executeQuery("select * from amiti_db.employee");
		
		while(rs.next())
		{
			int eid=rs.getInt("emp_id");
			String ename=rs.getString("emp_name");
			int esal=rs.getInt("salary");
			String eloc=rs.getString("loc");
			
			System.out.println(eid+" "+ename+" "+esal+" "+eloc);
			
		}
		con.close();
	}

}

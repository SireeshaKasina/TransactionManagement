package daos;
import beans.CustomerBean;
import db.connection.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustRegDao
{
	int k=0;
	public int reg(CustomerBean cb)
	{
		try {
			Connection con =DBConnection.getConnection();
			PreparedStatement ps1=con.prepareStatement("insert into bankEmp values(?,?,?,?)");
			ps1.setString(1,cb.getfName());
			ps1.setString(2,cb.getEmail());
			ps1.setString(3, cb.getUserName());
			ps1.setString(4, cb.getPword());			
			k=ps1.executeUpdate();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		
		return k;
	}
}
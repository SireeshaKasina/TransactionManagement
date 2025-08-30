package daos;

import java.sql.Connection;
import java.sql.PreparedStatement;

import db.connection.DBConnection;

public class CloseAccountDao
{
	int k=0;
	public int close(long accno)
	{
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement
					("delete from bankdetails where accno=?");
			ps.setLong(1, accno);
			k = ps.executeUpdate();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return k;
		
	}

}

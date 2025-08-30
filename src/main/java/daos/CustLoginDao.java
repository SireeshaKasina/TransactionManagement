package daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import beans.CustomerBean;
import db.connection.*;
public class CustLoginDao 
{
	public CustomerBean cb=null;
	public CustomerBean login(String uN,String pWord)
	{
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement
					("select * from bankEmp where username=? and pword=?");
			ps.setString(1, uN);
			ps.setString(2, pWord);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				cb=new CustomerBean();
				cb.setUserName(rs.getString(3));
				cb.setPword(rs.getString(4));
				cb.setEmail(rs.getString(2));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return cb;
	}

}

package daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import beans.BankDetailsBean;
import db.connection.DBConnection;

public class BalanceDao
{
	public BankDetailsBean bb=null;
	public BankDetailsBean balance(long accno)
	{
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from BankDetails where accno=?");
			ps.setLong(1, accno);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				bb=new BankDetailsBean();
				bb.setAccno(accno);
				bb.setBalance(rs.getDouble(2));
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return bb;

	}
}

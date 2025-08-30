package daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import beans.BankDetailsBean;
import db.connection.DBConnection;

public class WithdrawDao
{
	int k=0;
	public int withdraw(long accno,double amount)
	{
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps1=con.prepareStatement("update BankDetails set balance=balance-? where accno=?");
			ps1.setDouble(1, amount);
			ps1.setLong(2, accno);
			k = ps1.executeUpdate();			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return k;
	}

}


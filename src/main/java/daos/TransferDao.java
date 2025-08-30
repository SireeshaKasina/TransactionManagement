package daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.connection.DBConnection;

public class TransferDao
{
	public String transfer(long haccno,long taccno,double amount)
	{
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps1=con.prepareStatement
					("select * from bankdetails where accno=?");
			PreparedStatement ps2=con.prepareStatement
					("update bankdetails set balance=balance+? where accno=?");
			con.setAutoCommit(false);
			ps1.setLong(1, haccno);
			ResultSet rs1 = ps1.executeQuery();
			if(rs1.next())
			{
				double balance=rs1.getDouble(2);
				ps1.setLong(1, taccno);
				ResultSet rs2 = ps1.executeQuery();
				if(rs2.next())
				{
					if(amount<=balance)
					{
						ps2.setDouble(1, -amount);
						ps2.setLong(2, haccno);
						int p = ps2.executeUpdate();
						ps2.setDouble(1, +amount);
						ps2.setLong(2, taccno);
						int q = ps2.executeUpdate();
						if(p==1 && q==1)
						{
							con.commit();
							return "Transaction Successfully...";
							
						}
						else
							return "Transaction Failed...";
					}
					else
						return "InSufficient funds...";
					
					
				}
				else
					return "Invalid TargetAccno";
				
			}
			else
				return "Invalid HomeAccno...";
			
		}
		catch (Exception e)
		{
			e.printStackTrace();
			return "error";
			
		}
	}

}

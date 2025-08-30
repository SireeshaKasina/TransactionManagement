package servlets;

import java.io.IOException;
import java.rmi.ServerException;

import beans.BankDetailsBean;
import daos.DepositDao;
import daos.WithdrawDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@SuppressWarnings("serial")
@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException
	{
		long accno=Long.parseLong(req.getParameter("accno"));
		double amout=Double.parseDouble(req.getParameter("amount"));
		int k=new WithdrawDao().withdraw(accno, amout);
		if(k>0)
		{
			req.setAttribute("msg", "Amount Withdraw Successfully....<br>");
			req.getRequestDispatcher("Withdraw.jsp").forward(req, res);
		}
		else
		{
			req.setAttribute("msg", "Invalid Account Number");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		
	}

}


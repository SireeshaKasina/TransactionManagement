package servlets;

import java.io.IOException;
import java.rmi.ServerException;

import beans.BankDetailsBean;
import daos.DepositDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
@WebServlet("/deposit")
public class DepositServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException
	{
		long haccno=Long.parseLong(req.getParameter("accno"));
		double amout=Double.parseDouble(req.getParameter("amount"));
		int k=new DepositDao().deposit(haccno, amout);
		if(k>0)
		{
			req.setAttribute("msg", "Amount Deposit Successfully....<br>");
			req.getRequestDispatcher("Deposit.jsp").forward(req, res);
		}
		else
		{
			req.setAttribute("msg", "Invalid Account Number");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		
	}

}

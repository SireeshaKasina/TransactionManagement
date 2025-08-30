package servlets;
import java.io.*;

import beans.BankDetailsBean;
import daos.BalanceDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
@WebServlet("/balance")
public class BalanceServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		long accNo=Long.parseLong(req.getParameter("accno"));
		BankDetailsBean bb=new BalanceDao().balance(accNo);
		if(bb==null)
		{
			req.setAttribute("msg","Invalid Account number");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		else
		{
			HttpSession hs=req.getSession();
			hs.setAttribute("bBean", bb);
			req.getRequestDispatcher("Balance.jsp").forward(req, res);
		}		
		
		
	}

}

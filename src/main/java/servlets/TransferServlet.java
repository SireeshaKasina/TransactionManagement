package servlets;

import java.io.IOException;

import daos.TransferDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/transfer")
public class TransferServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException 
	{
		long haccno=Long.parseLong(req.getParameter("haccno"));
		long taccno=Long.parseLong(req.getParameter("taccno"));
		double amount=Double.parseDouble(req.getParameter("amount"));
		TransferDao tb=new TransferDao();
		String result=tb.transfer(haccno, taccno, amount);
		req.setAttribute("msg", result);
		req.getRequestDispatcher("Transfer.jsp").forward(req, res);
		
	}

}

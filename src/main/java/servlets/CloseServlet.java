package servlets;

import java.io.IOException;

import daos.CloseAccountDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/close")
public class CloseServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
	{
		long accno=Long.parseLong(req.getParameter("accno"));
		int k=new CloseAccountDao().close(accno);
		if(k>0)
		{
			req.setAttribute("close", "Account Closed successfully...<br>");
			req.getRequestDispatcher("CloseAccount.jsp").forward(req, res);
		}
		else
		{
			req.setAttribute("msg", "Account closure failed...<br>");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		
	}

}

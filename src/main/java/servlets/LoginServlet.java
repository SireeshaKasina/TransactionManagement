package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import beans.BankDetailsBean;
import beans.CustomerBean;
import daos.CustLoginDao;
@SuppressWarnings("serial")
@WebServlet("/login")
public class LoginServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException 
	{
		String userName=req.getParameter("username");
		String pword=req.getParameter("pword");
		CustomerBean cb=new CustLoginDao().login(userName, pword);
		if(cb==null)
		{
			req.setAttribute("msg", "Invalid Login Process...<br>");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		else
		{
			HttpSession hs=req.getSession();			
			hs.setAttribute("cbean", cb);
			req.getRequestDispatcher("CustLoginSuccess.jsp").forward(req, res);							
		}
		
	}

}

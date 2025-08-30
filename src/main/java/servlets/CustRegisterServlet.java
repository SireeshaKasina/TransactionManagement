package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import beans.CustomerBean;
import daos.CustRegDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@SuppressWarnings("serial")
@WebServlet("/custreg")
public class CustRegisterServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
	{
		String fullName=req.getParameter("fullname");
		String Email=req.getParameter("email");
		String UserName=req.getParameter("username");
		String Password=req.getParameter("password");
		String CPassword=req.getParameter("cpassword");
		if(Password.equals(CPassword))
		{
			CustomerBean cb=new CustomerBean();
			cb.setfName(fullName);
			cb.setEmail(Email);
			cb.setUserName(UserName);
			cb.setPword(Password);
			int k=new CustRegDao().reg(cb);
			if(k>0)
			{
				req.setAttribute("msg", "Registration Successfully Completed....");
				req.getRequestDispatcher("RegisterSuccess.jsp").forward(req, res);
			}
			else
			{
				req.setAttribute("msg", "Registarion failed");
				req.getRequestDispatcher("Msg.jsp").forward(req, res);
			}
		
		}
		else
		{
			req.setAttribute("msg", "Invalid password");
			req.getRequestDispatcher("Msg.jsp").forward(req, res);
		}
		
	}
	

}

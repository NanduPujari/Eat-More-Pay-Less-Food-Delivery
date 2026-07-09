package com.app;

import java.io.IOException;
import java.io.PrintWriter;

import org.mindrot.jbcrypt.BCrypt;

import com.app.DAOImpl.userDAOImpl;
import com.app.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		HttpSession session = req.getSession();
		
		userDAOImpl userDAOImpl = new userDAOImpl();
		User user = userDAOImpl.getUserByemail(email);
		
		String storedPassword = user.getPassword();
		
		PrintWriter out = resp.getWriter();
		
		if(BCrypt.checkpw(password, storedPassword)){
			
			session.setAttribute("user", user);
			out.println("Login Successful");
			String redirect = (String) session.getAttribute("redirectAfterLogin");

			        
			if (redirect != null) {

			    session.removeAttribute("redirectAfterLogin");

			    resp.sendRedirect(redirect);

			} else {

			    resp.sendRedirect("callRestaurantServlet");
			}
		}
		else {
			out.println("Wrong Email or Password Please Try agian");
			resp.sendRedirect("login.html");
		}
		
		
		
	}

}

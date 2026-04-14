//Task--->SignUp using HttpServlet   -->9|3|26
package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SignupPageUsingHttpServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String sname = req.getParameter("sname");
		int sid = Integer.parseInt( req.getParameter("sid")) ;
		PrintWriter out = resp.getWriter();
		out.println("<head>");
		out.println("<body>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/users", "root", "12345");
			
				PreparedStatement ps = con.prepareStatement("insert into student values (?,?,?,?) ");
				ps.setString(1, email);
				ps.setString(2, password);
				ps.setString(3, sname);
				ps.setInt(4, sid);
				ps.executeUpdate();
//				System.out.println("Registration Successful");				
				out.println("<h1>Registration Successful</h1>");
		}
		
		 catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		out.println("</body>");
		out.println("</head>");
				
	}
}

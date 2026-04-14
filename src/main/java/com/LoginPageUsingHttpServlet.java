//Task--->Login using HttpServlet   -->9|3|26
package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginPageUsingHttpServlet extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			String email = req.getParameter("email");
			String password = req.getParameter("password");
			
			PrintWriter out = resp.getWriter();
			out.println("<head>");
			out.println("<body>");
			
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/users", "root", "12345");
				
					PreparedStatement ps = con.prepareStatement("Select * from person where email=? ");
					ps.setString(1,email);
					
					ResultSet rs = ps.executeQuery();
					
					if(rs.next()) {
						if(password.equals(rs.getString("password"))) {
							out.println("<h1>Login Succesful</h1>");
						}
						else {
							out.println("<h1>Login Failed</h1>");
						}
						
					}
					else {
						out.println("<h1>User Not Found </h1>");
					}
				
			} catch (ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}
				out.println("</body>");
				out.println("</head>");
			
		}
}

package in.sv.backend;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class login extends HttpServlet
{
	protected void service(HttpServletRequest  request, HttpServletResponse  response) throws ServletException
	{
		System.out.println("i am login mathod");
	}

}

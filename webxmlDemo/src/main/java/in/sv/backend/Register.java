package in.sv.backend;

import java.io.IOException;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

public class Register extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
    	
    	System.out.println("this is register mathod");

        response.setContentType("text/html");
        response.getWriter().println("<h1>Register Servlet Working</h1>");
    }
}

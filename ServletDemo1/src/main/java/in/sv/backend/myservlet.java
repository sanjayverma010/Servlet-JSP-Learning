package in.sv.backend;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class myservlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name1");
        String gmail = req.getParameter("gmail1");

        System.out.println("Name = " + name);
        System.out.println("Gmail = " + gmail);

        PrintWriter out = resp.getWriter();
        out.println("Name = " + name);
        out.println("<br>");
        out.println("Gmail = " + gmail);
    }
}
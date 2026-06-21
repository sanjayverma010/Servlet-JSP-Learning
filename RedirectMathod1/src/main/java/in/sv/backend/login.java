package in.sv.backend;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@SuppressWarnings("serial")
@WebServlet("/login")
public class login extends HttpServlet {

    protected void service(HttpServletRequest res,
                           HttpServletResponse resp)
            throws ServletException, IOException {

        String email = res.getParameter("email");
        String pass = res.getParameter("pass1");

        if ("hello@gmail.com".equals(email)
                && "hello123".equals(pass)) {

           //  res.setAttribute("name_key", "Sanjay Verma");
        	HttpSession session = res.getSession();
        	session.setAttribute("name_key", "sanjay verma");

            RequestDispatcher rd =
                    res.getRequestDispatcher("/profile.jsp");

            rd.forward(res, resp);

        } else {

            RequestDispatcher rd =
                    res.getRequestDispatcher("/index.html");

            rd.forward(res, resp);
        }
    }
}
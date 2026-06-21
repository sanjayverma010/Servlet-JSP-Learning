import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/mylogin")
public class login extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String myemail = request.getParameter("email1");
        String pass = request.getParameter("pass1");

        System.out.println("Email = " + myemail);
        System.out.println("Password = " + pass);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if ("good@gmail.com".equals(myemail)
                && "goood123".equals(pass)) {

            out.println("<h2>Login Successful</h2>");
            System.out.println("login successful");

        } else {

            out.println("<h2>Invalid Email or Password</h2>");
            System.out.println("you are not eligible");
        }
    }
}
package iuh.fit.se.baitaptuan1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "loginServlet",
        value = "/login",
        initParams  = {
                @WebInitParam(name = "username", value = "admin"),
                @WebInitParam(name = "password", value = "123456")
        }
)
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        PrintWriter writer = resp.getWriter();

        writer.println("<html><body>");
        writer.println("<h1> Form Login </h1>");

        writer.println("<h3> Username : "+req.getParameter("username") +" </h3>");

        writer.println("<h3> Password : "+req.getParameter("password") +" </h3>");

        writer.println("</body></html>");

        writer.flush();
        writer.close();

    }
}

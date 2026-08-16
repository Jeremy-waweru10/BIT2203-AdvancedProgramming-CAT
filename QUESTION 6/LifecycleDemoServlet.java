import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class LifecycleDemoServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        System.out.println("init() method called");
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        response.getWriter().println(
                "<h1>Servlet Lifecycle Demo</h1>"
        );

        response.getWriter().println(
                "<p>doGet() method called.</p>"
        );

        System.out.println("doGet() method called");
    }

    @Override
    public void destroy() {
        System.out.println("destroy() method called");
    }
}
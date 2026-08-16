import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCartServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String item = request.getParameter("item");

        HttpSession session = request.getSession();

        List<String> cart =
                (List<String>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();

            session.setAttribute("cart", cart);
        }

        cart.add(item);

        response.setContentType("text/html");

        response.getWriter().println(
                "<h2>Item added to cart successfully.</h2>"
        );

        response.getWriter().println(
                "<p>Item: " + item + "</p>"
        );

        response.getWriter().println(
                "<a href='index.html'>Add another item</a><br>"
        );

        response.getWriter().println(
                "<a href='cart'>View cart</a>"
        );
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        List<String> cart =
                (List<String>) session.getAttribute("cart");

        response.setContentType("text/html");

        response.getWriter().println(
                "<h1>Shopping Cart</h1>"
        );

        if (cart == null || cart.isEmpty()) {

            response.getWriter().println(
                    "<p>Your cart is empty.</p>"
            );

        } else {

            response.getWriter().println("<ul>");

            for (String item : cart) {

                response.getWriter().println(
                        "<li>" + item + "</li>"
                );
            }

            response.getWriter().println("</ul>");
        }

        response.getWriter().println(
                "<a href='index.html'>Back to Shopping</a>"
        );
    }
}
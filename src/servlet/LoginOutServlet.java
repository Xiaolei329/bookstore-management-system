/**
 * @Title BookTest2
 * @Package servlet
 * @author Penghui Lei
 * @date 2024/6/13
 * @version 11.0
 */
package servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name="LoginOutServlet", urlPatterns={"/LoginOutServlet"})
public class LoginOutServlet extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession();
        session.setAttribute("username", null);

        resp.sendRedirect("login.jsp");
    }
}

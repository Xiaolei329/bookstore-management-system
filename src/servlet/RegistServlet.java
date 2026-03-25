/**
 * @Title BookTest2
 * @Package servlet
 * @author Penghui Lei
 * @date 2024/6/6
 * @version 11.0
 */
package servlet;

import Dao.BaseDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.*;

@WebServlet(name="RegistServlet", urlPatterns={"/RegistServlet"})

public class RegistServlet extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        //在此接收输入的搜索内容
        String re_userName = req.getParameter("userName");
        String re_passWord = req.getParameter("passWord");
        String re_email = req.getParameter("email");

        Connection connection = null;
        connection = BaseDao.getConnection();
        PreparedStatement preparedStatement = null;
        HttpSession session = req.getSession();
        try
        {
            try {
                preparedStatement = connection.prepareStatement("INSERT into userinfo values (?, ?, ?)");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            try {
                preparedStatement.setString(1,re_userName);
                preparedStatement.setString(2,re_passWord);
                preparedStatement.setString(3,re_email);
                int update = preparedStatement.executeUpdate();
                if(update == 1)
                {
                    resp.sendRedirect("register_success.jsp");
                    session.setAttribute("username", re_userName);
                }
                else
                {
                    resp.sendRedirect("register.jsp");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }


    }

}

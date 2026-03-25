/**
 * @Title BookTest2
 * @Package servlet
 * @author Penghui Lei
 * @date 2024/6/9
 * @version 11.0
 */
package servlet;

import Bean.UserInfo;
import Biz.UserInfoBiz;
import Biz.UserInfoBizImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name="LoginServlet", urlPatterns={"/LoginServlet"})

public class LoginServlet extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String lo_id = req.getParameter("userName");
        String lo_pwd = req.getParameter("passWord");

        UserInfo userInfo = new UserInfo();
        userInfo.setUsername(lo_id);
        userInfo.setPassword(lo_pwd);
        UserInfoBiz userInfoBiz = new UserInfoBizImpl();
        boolean flag = userInfoBiz.login(userInfo);
        HttpSession session = req.getSession();
        if(flag)
        {
            session.setAttribute("username", lo_id);
            resp.sendRedirect("index.jsp");
        }
        else
        {
            resp.sendRedirect("login.jsp");
        }
    }
}

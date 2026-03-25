/**
 * @Title BookTest2
 * @Package servlet
 * @author Penghui Lei
 * @date 2024/6/9
 * @version 11.0
 */
package servlet;

import Bean.Book;
import Dao.OrderBoughtDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name="BoughtServlet", urlPatterns={"/BoughtServlet"})
public class BoughtServlet extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        OrderBoughtDao orderBoughtDao = new OrderBoughtDao();

        HttpSession session = req.getSession();

        // 获取购物车中的书
        List<Book> cart = (List<Book>) session.getAttribute("cart");

        if (cart != null && !cart.isEmpty()) {
            // 将购物车中的书籍信息保存到数据库
            orderBoughtDao.boughtOrder(cart, session);

            // 清空购物车
            session.setAttribute("cart", new ArrayList<>());

            // 清空session中存储的总价等其它信息（如果有）
            session.setAttribute("totalPrice", null);
            // 可以根据需要清除其它属性

            // 设置提示信息，告知用户购买成功
            session.setAttribute("message", "购买成功！");
        } else {
            // 设置提示信息，告知用户购物车为空
            session.setAttribute("message", "购物车为空！");
        }

        // 重定向到订单成功页面或者购物车页面
        resp.sendRedirect("shopping-success.jsp"); // 假设有一个订单成功的页面
    }
}

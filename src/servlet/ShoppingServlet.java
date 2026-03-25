/**
 * @Title BookTest2
 * @Package servlet
 * @author Penghui Lei
 * @date 2024/6/10
 * @version 11.0
 */
package servlet;

import Bean.Book;
import Dao.OrderBoughtDao;
import Dao.ShoppingDisplayDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name="ShoppingServlet", urlPatterns={"/ShoppingServlet"})
public class ShoppingServlet extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        String[] bookIds = req.getParameterValues("bookId");
        List<String> selectedBookList = bookIds != null ? List.of(bookIds) : new ArrayList<>();

        HttpSession session = req.getSession();
        List<Book> cart = (List<Book>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        // 获取购物车中书的总价
        double totalPrice = 0.0;
        if (!cart.isEmpty()) {
            for (Book book : cart) {
                totalPrice += book.getCount() * book.getPrice();
            }
        }
        session.setAttribute("totalPrice", totalPrice);

        // 添加书到购物车
        ShoppingDisplayDao shoppingDisplayDao = new ShoppingDisplayDao();
        List<Book> selectedBooks = shoppingDisplayDao.findshoppingbooklist(selectedBookList);
        for (Book selectedBook : selectedBooks) {
            //检查是否重复
            boolean exists = false;
            for (Book cartBook : cart) {
                if (cartBook.getBookname().equals(selectedBook.getBookname())) {
                    cartBook.setCount(cartBook.getCount()+ 1);
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                cart.add(selectedBook);
            }
        }

        // 更新购物车中的书籍总价
        totalPrice = 0.0;
        for (Book book : cart) {
            totalPrice += book.getCount() * book.getPrice();
        }
        session.setAttribute("totalPrice", totalPrice);

        // 重定向到购物车显示页面
        resp.sendRedirect("shopping.jsp");
    }

}

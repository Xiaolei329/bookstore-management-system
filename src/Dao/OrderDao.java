/**
 * @Title BookTest
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/5/30
 * @version 11.0
 */
package Dao;

import Bean.Book;
import Bean.OrderInfo;

import javax.servlet.http.HttpSession;
import java.util.List;

public interface OrderDao
{
    public boolean boughtOrder(List<Book> cart, HttpSession session);
}

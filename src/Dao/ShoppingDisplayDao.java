/**
 * @Title BookTest2
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/6/9
 * @version 11.0
 */
package Dao;

import Bean.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShoppingDisplayDao implements ShoppingDao {
    @Override
    public List<Book> findshoppingbooklist(List<String> bookId) {
        Connection connection = null;
        connection = BaseDao.getConnection();
        Statement statement = null;
        ResultSet resultSet = null;

        List<Book> books = new ArrayList<>();
        String inSql = String.join("','", bookId);
        String sql = "SELECT * FROM book WHERE bookid IN ('" + inSql + "')";

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            {
                while (rs.next()) {
                    Book book = new Book();
                    book.setCount(1);
                    book.setBookid(rs.getInt("bookid"));
                    book.setBookname(rs.getString("bookname"));
                    book.setPrice(rs.getFloat("price"));
                    book.setStock(rs.getInt("stock"));
                    book.setImages(rs.getString("images"));
                    books.add(book);
                }
            }
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return books;
    }
}

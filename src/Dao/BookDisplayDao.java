/**
 * @Title NewBookTest
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/5/31
 * @version 11.0
 */
package Dao;

import Bean.Book;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

//将书列表展示主界面的逻辑操作
public class BookDisplayDao implements BookDao
{
    @Override
    public List<Book> findbooklist(Book book)
    {
        Connection connection = null;
        connection = BaseDao.getConnection();
        Statement statement = null;
        ResultSet resultSet = null;
        List bookList = new ArrayList<>();
        try {
            statement = connection.createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        String str = "select * from book";
        try {
            resultSet = statement.executeQuery(str);
            while(resultSet.next()){
                book=new Book();
                book.setBookid(resultSet.getInt("bookid"));
                book.setBookname(resultSet.getString("bookname"));
                book.setPrice(resultSet.getFloat("price"));
                book.setStock(resultSet.getInt("stock"));
                book.setImages(resultSet.getString("images"));
                bookList.add(book);
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
        finally
        {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return bookList;
    }
}

/**
 * @Title BookTest2
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/6/9
 * @version 11.0
 */
package Dao;

import Bean.Book;

import javax.servlet.http.HttpSession;
import java.sql.*;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrderBoughtDao implements OrderDao
{
    @Override
    public boolean boughtOrder(List<Book> cart, HttpSession session)
    {
        Connection connection = null;
        connection = BaseDao.getConnection();
        PreparedStatement preparedStatement = null;
        Statement statement = null;
        int order_resultSet = 0;
        ResultSet orderid_resultSet = null;
        int orderid = 0;

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String formattedDateTime = now.format(formatter);

        String user = (String)session.getAttribute("username");
        System.out.println("user::"+user);

        String orderSql = "INSERT into orderinfo(username)" + "VALUES('"+user+"');";
        try {
            statement = connection.createStatement();
            order_resultSet = statement.executeUpdate(orderSql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(order_resultSet > 0)
        {
            String orderidSql ="SELECT MAX(orderid) as oid FROM orderinfo;";
            try {
                orderid_resultSet = statement.executeQuery(orderidSql);
                while(orderid_resultSet.next())
                {
                    orderid = orderid_resultSet.getInt("oid");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            String orderinfoSql =
                    "INSERT into item(orderid,bookid,createdate,count,price,totalprice,statusinfo)\n" +
                    "VALUES(?,?,?,?,?,?,?);";
            try {
                preparedStatement = connection.prepareStatement(orderinfoSql);
                for (Book book : cart)
                {
                    preparedStatement.setInt(1,orderid);
                    preparedStatement.setInt(2, book.getBookid());
                    System.out.println(book.getBookid());
                    preparedStatement.setString(3, formattedDateTime);
                    preparedStatement.setInt(4, book.getCount());
                    preparedStatement.setFloat(5, book.getPrice());
                    preparedStatement.setFloat(6, book.getCount() * book.getPrice());
                    preparedStatement.setString(7,"未完成");
                    preparedStatement.executeUpdate();
                    preparedStatement.clearParameters();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return true;
    }
}

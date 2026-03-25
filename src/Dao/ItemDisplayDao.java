/**
 * @Title BookTest2
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/6/6
 * @version 11.0
 */
package Dao;

import Bean.Item;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ItemDisplayDao implements ItemDao
{
    //将订单列表展示订单界面的逻辑操作
    @Override
    public List<Item> finditemlist(Item item)
    {
        Connection connection = null;
        connection = BaseDao.getConnection();
        Statement statement = null;
        ResultSet resultSet = null;
        List<Item> itemList = new ArrayList<>();
        try {
            statement = connection.createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        String str = "SELECT itemid,item.orderid,book.bookid,images,orderinfo.username,item.price,item.totalprice,item.createdate,item.statusinfo\n" +
                "FROM userinfo,item,book,orderinfo\n" +
                "WHERE userinfo.username=orderinfo.username and item.orderid=orderinfo.orderid and item.bookid = book.bookid";
        try {
            resultSet = statement.executeQuery(str);
            while(resultSet.next()){
                item=new Item();
                item.setItemid(resultSet.getInt("itemid"));
                item.setOrderid(resultSet.getInt("orderid"));
                item.setBookid(resultSet.getInt("bookid"));
                item.setImages(resultSet.getString("images"));
                item.setUsername(resultSet.getString("username"));
                item.setPrice(resultSet.getFloat("price"));
                item.setTotalprice(resultSet.getFloat("totalprice"));
                item.setCreatedate(resultSet.getString("createdate"));
                item.setStatusinfo(resultSet.getString("statusinfo"));
                itemList.add(item);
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
        return itemList;
    }
}

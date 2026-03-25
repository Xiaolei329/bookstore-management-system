/**
 * @Title BookTest
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/5/30
 * @version 11.0
 */
package Dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class BaseDao
{
    //数据库连接操作
    static Connection connection = null;
    public static Connection getConnection()
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/librarytest";
            connection = DriverManager.getConnection(url,"root","admin");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return connection;
    }
}

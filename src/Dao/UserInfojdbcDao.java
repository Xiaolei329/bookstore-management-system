/**
 * @Title BookTest2
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/6/9
 * @version 11.0
 */
package Dao;

import Bean.UserInfo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserInfojdbcDao implements UserInfoDao
{
    //确认用户信息并完成登录
    @Override
    public boolean findUser(UserInfo userInfo)
    {
        Connection connection = null;
        connection = BaseDao.getConnection();
        Statement statement = null;
        ResultSet resultSet = null;
        boolean valid = false;
        try
        {
            try {
                statement = connection.createStatement();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            String sql = "select password from userinfo where username = '" + userInfo.getUsername() + "'";
            try {
                resultSet = statement.executeQuery(sql);
                if (resultSet.next() && resultSet.getString("password").equals(userInfo.getPassword()))
                {
                    valid = true;
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return valid;
    }
}

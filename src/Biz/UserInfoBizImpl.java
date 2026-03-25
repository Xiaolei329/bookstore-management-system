/**
 * @Title BookTest
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/5/30
 * @version 11.0
 */
package Biz;

import Bean.UserInfo;
import Dao.UserInfoDao;
import Dao.UserInfojdbcDao;

public class UserInfoBizImpl implements UserInfoBiz
{
    //用户登录逻辑
    @Override
    public boolean login(UserInfo userInfo) {
        UserInfoDao userInfoDao = new UserInfojdbcDao();
        boolean flag = userInfoDao.findUser(userInfo);
        return flag;
    }
}

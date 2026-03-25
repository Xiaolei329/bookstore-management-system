/**
 * @Title BookTest
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/5/30
 * @version 11.0
 */
package Biz;

import Bean.Item;
import Dao.ItemDisplayDao;

import java.util.List;

public class ItemBizImpl implements ItemBiz
{
    //订单界面展示的订单的列表
    @Override
    public List<Item> itemlist(Item item) {
        ItemDisplayDao itemDisplayDao = new ItemDisplayDao();
        List<Item> iList = itemDisplayDao.finditemlist(item);
        return iList;
    }
}

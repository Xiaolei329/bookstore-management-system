/**
 * @Title BookTest
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/5/30
 * @version 11.0
 */
package Biz;

import Bean.Book;
import Dao.BookDisplayDao;

import java.util.List;

public class BookBizImpl implements BookBiz
{

    //主页展示的书的列表
    @Override
    public List<Book> booklist(Book book) {
        BookDisplayDao bookDisplayDao = new BookDisplayDao();
        List<Book> bList = bookDisplayDao.findbooklist(book);
        return bList;
    }
}

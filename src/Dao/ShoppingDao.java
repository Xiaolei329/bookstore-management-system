/**
 * @Title BookTest2
 * @Package Dao
 * @author Penghui Lei
 * @date 2024/6/9
 * @version 11.0
 */
package Dao;

import Bean.Book;

import java.util.List;

public interface ShoppingDao
{
    public List<Book> findshoppingbooklist(List<String> bookId);
}

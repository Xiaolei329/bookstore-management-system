package Dao;

import Bean.Book;

import java.util.List;

public interface BookDao
{
    public List<Book> findbooklist(Book book);
}

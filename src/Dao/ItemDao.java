package Dao;

import Bean.Book;
import Bean.Item;

import java.util.List;

public interface ItemDao
{
    public List<Item> finditemlist(Item item);
}

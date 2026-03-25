/**
 * @Title BookTest
 * @Package Bean
 * @author Penghui Lei
 * @date 2024/5/30
 * @version 11.0
 */
package Bean;

public class Book
{
    private int bookid;
    private String bookname;
    private String images;
    private int stock;
    private float price;
    private float totleprices;  //购物车的商品总价
    private int count;      //购物车的购买数量

    public Book() {
    }

    public int getBookid() {
        return bookid;
    }

    public void setBookid(int bookid) {
        this.bookid = bookid;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getTotleprices() {
        return totleprices;
    }

    public void setTotleprices(float totleprices) {
        this.totleprices = totleprices;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}

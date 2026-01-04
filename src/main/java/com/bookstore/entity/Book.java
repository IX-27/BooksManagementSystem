package com.bookstore.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 类：Book（图书）
 * 表示图书馆中的图书实体
 * 包含图书的基本信息和状态管理
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ISBN（唯一标识）
     */
    private String isbn;

    /**
     * 书名
     */
    private String title;

    /**
     * 作者
     */
    private String author;

    /**
     * 出版社
     */
    private String publisher;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 总数量
     */
    private int totalQuantity;

    /**
     * 可借数量
     */
    private int availableQuantity;

    /**
     * 是否可借
     */
    private boolean borrowable;

    /**
     * 图书分类
     */
    private String category;

    /**
     * 图书描述
     */
    private String description;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 无参构造方法
     */
    public Book() {
    }

    /**
     * 重载构造方法：包含必要信息
     *
     * @param isbn   ISBN
     * @param title  书名
     * @param author 作者
     */
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalQuantity = 1;
        this.availableQuantity = 1;
        this.borrowable = true;
    }

    /**
     * 重载构造方法：包含完整信息
     *
     * @param isbn            ISBN
     * @param title           书名
     * @param author          作者
     * @param publisher       出版社
     * @param price           价格
     * @param totalQuantity   总数量
     * @param availableQuantity 可借数量
     * @param category        分类
     */
    public Book(String isbn, String title, String author, String publisher,
                BigDecimal price, int totalQuantity, int availableQuantity, String category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity;
        this.category = category;
        this.borrowable = availableQuantity > 0;
    }

    /**
     * 更新图书状态
     * 根据可借数量自动更新是否可借的状态
     */
    public void updateStatus() {
        this.borrowable = this.availableQuantity > 0;
    }

    /**
     * 借出图书
     * 减少可借数量
     *
     * @return 是否借出成功
     */
    public boolean borrow() {
        if (!borrowable || availableQuantity <= 0) {
            return false;
        }
        availableQuantity--;
        updateStatus();
        return true;
    }

    /**
     * 归还图书
     * 增加可借数量
     *
     * @return 是否归还成功
     */
    public boolean returnBook() {
        if (availableQuantity >= totalQuantity) {
            return false;
        }
        availableQuantity++;
        updateStatus();
        return true;
    }

    /**
     * 增加库存
     *
     * @param quantity 增加的数量
     */
    public void addStock(int quantity) {
        if (quantity > 0) {
            this.totalQuantity += quantity;
            this.availableQuantity += quantity;
            updateStatus();
        }
    }

    /**
     * 获取借出数量
     *
     * @return 已借出的数量
     */
    public int getBorrowedQuantity() {
        return totalQuantity - availableQuantity;
    }

    /**
     * 获取库存状态描述
     *
     * @return 状态描述
     */
    public String getStockStatus() {
        if (!borrowable) {
            return "不可借";
        } else if (availableQuantity == 0) {
            return "缺货";
        } else if (availableQuantity <= 3) {
            return "紧张";
        } else {
            return "充足";
        }
    }

    /**
     * 检查是否有超期借阅
     *
     * @return 是否超期
     */
    public boolean hasOverdueBorrow() {
        return getBorrowedQuantity() > 0 && availableQuantity == 0;
    }

    // Getter 和 Setter 方法

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
        updateStatus();
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
        updateStatus();
    }

    public boolean isBorrowable() {
        return borrowable;
    }

    public void setBorrowable(boolean borrowable) {
        this.borrowable = borrowable;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publisher='" + publisher + '\'' +
                ", price=" + price +
                ", totalQuantity=" + totalQuantity +
                ", availableQuantity=" + availableQuantity +
                ", borrowable=" + borrowable +
                ", category='" + category + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Book book = (Book) o;

        return isbn != null ? isbn.equals(book.isbn) : book.isbn == null;
    }

    @Override
    public int hashCode() {
        return isbn != null ? isbn.hashCode() : 0;
    }
}

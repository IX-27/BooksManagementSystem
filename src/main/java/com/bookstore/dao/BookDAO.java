package com.bookstore.dao;

import com.bookstore.entity.Book;

import java.util.List;

/**
 * 接口：BookDAO（图书数据访问接口）
 * 继承BaseDAO接口，添加图书特有的查询方法
 * 体现了接口的扩展性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public interface BookDAO extends BaseDAO<Book, String> {

    /**
     * 根据书名模糊查询
     *
     * @param title 书名（支持部分匹配）
     * @return 图书列表
     */
    List<Book> findByTitle(String title);

    /**
     * 根据作者查询
     *
     * @param author 作者姓名
     * @return 图书列表
     */
    List<Book> findByAuthor(String author);

    /**
     * 根据出版社查询
     *
     * @param publisher 出版社名称
     * @return 图书列表
     */
    List<Book> findByPublisher(String publisher);

    /**
     * 根据分类查询
     *
     * @param category 图书分类
     * @return 图书列表
     */
    List<Book> findByCategory(String category);

    /**
     * 查询所有可借的图书
     *
     * @return 可借图书列表
     */
    List<Book> findBorrowableBooks();

    /**
     * 查询库存不足的图书
     *
     * @param threshold 阈值
     * @return 库存不足的图书列表
     */
    List<Book> findLowStockBooks(int threshold);

    /**
     * 多条件组合查询
     *
     * @param title     书名（可为null）
     * @param author    作者（可为null）
     * @param category  分类（可为null）
     * @return 符合条件的图书列表
     */
    List<Book> findByConditions(String title, String author, String category);

    /**
     * 更新图书库存
     *
     * @param isbn       ISBN
     * @param quantity   变化量（正数增加，负数减少）
     * @return 是否更新成功
     */
    boolean updateStock(String isbn, int quantity);

    /**
     * 借出图书
     * 减少可借数量
     *
     * @param isbn ISBN
     * @return 是否借出成功
     */
    boolean borrowBook(String isbn);

    /**
     * 归还图书
     * 增加可借数量
     *
     * @param isbn ISBN
     * @return 是否归还成功
     */
    boolean returnBook(String isbn);
}

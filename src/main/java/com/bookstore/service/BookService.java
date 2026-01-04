package com.bookstore.service;

import com.bookstore.dao.BookDAO;
import com.bookstore.dao.impl.BookDAOImpl;
import com.bookstore.entity.Book;

import java.util.List;

/**
 * 类：BookService（图书服务类）
 * 提供图书管理的业务逻辑
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class BookService {

    private final BookDAO bookDAO;

    public BookService() {
        this.bookDAO = new BookDAOImpl();
    }

    public BookService(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    /**
     * 获取所有图书
     */
    public List<Book> getAllBooks() {
        return bookDAO.findAll();
    }

    /**
     * 根据ISBN获取图书
     */
    public Book getBookByIsbn(String isbn) {
        return bookDAO.findById(isbn);
    }

    /**
     * 添加图书
     */
    public boolean addBook(Book book) {
        return bookDAO.insert(book);
    }

    /**
     * 更新图书
     */
    public boolean updateBook(Book book) {
        return bookDAO.update(book);
    }

    /**
     * 删除图书
     */
    public boolean deleteBook(String isbn) {
        return bookDAO.deleteById(isbn);
    }

    /**
     * 搜索图书
     */
    public List<Book> searchBooks(String title, String author, String category) {
        return bookDAO.findByConditions(title, author, category);
    }

    /**
     * 获取可借图书
     */
    public List<Book> getBorrowableBooks() {
        return bookDAO.findBorrowableBooks();
    }

    /**
     * 检查图书是否存在
     */
    public boolean bookExists(String isbn) {
        return bookDAO.exists(isbn);
    }

    /**
     * 获取图书总数
     */
    public int getBookCount() {
        return bookDAO.count();
    }
}

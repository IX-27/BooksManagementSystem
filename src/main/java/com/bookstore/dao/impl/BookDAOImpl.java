package com.bookstore.dao.impl;

import com.bookstore.dao.BookDAO;
import com.bookstore.entity.Book;
import com.bookstore.util.DBUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 类：BookDAOImpl（图书数据访问实现类）
 * 实现BookDAO接口，提供图书的数据库操作
 * 体现了接口实现特性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class BookDAOImpl implements BookDAO {

    // SQL语句常量
    private static final String INSERT_SQL =
            "INSERT INTO books (isbn, book_title, author, publisher, price, " +
                    "total_quantity, available_quantity, is_borrowable, category, description) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL =
            "UPDATE books SET book_title=?, author=?, publisher=?, price=?, " +
                    "total_quantity=?, available_quantity=?, is_borrowable=?, " +
                    "category=?, description=?, update_time=? WHERE isbn=?";

    private static final String DELETE_SQL =
            "DELETE FROM books WHERE isbn=?";

    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM books WHERE isbn=?";

    private static final String SELECT_ALL_SQL =
            "SELECT * FROM books ORDER BY create_time DESC";

    private static final String COUNT_SQL =
            "SELECT COUNT(*) FROM books";

    private static final String EXISTS_SQL =
            "SELECT COUNT(*) FROM books WHERE isbn=?";

    private static final String SEARCH_BY_TITLE_SQL =
            "SELECT * FROM books WHERE book_title LIKE ?";

    private static final String SEARCH_BY_AUTHOR_SQL =
            "SELECT * FROM books WHERE author LIKE ?";

    private static final String SEARCH_BY_PUBLISHER_SQL =
            "SELECT * FROM books WHERE publisher LIKE ?";

    private static final String SEARCH_BY_CATEGORY_SQL =
            "SELECT * FROM books WHERE category=?";

    private static final String FIND_BORROWABLE_SQL =
            "SELECT * FROM books WHERE is_borrowable=TRUE AND available_quantity>0";

    private static final String FIND_LOW_STOCK_SQL =
            "SELECT * FROM books WHERE available_quantity <= ?";

    private static final String UPDATE_STOCK_SQL =
            "UPDATE books SET total_quantity=total_quantity+?, " +
                    "available_quantity=available_quantity+?, update_time=? WHERE isbn=?";

    private static final String BORROW_BOOK_SQL =
            "UPDATE books SET available_quantity=available_quantity-1, " +
                    "is_borrowable=(available_quantity-1>0), update_time=? " +
                    "WHERE isbn=? AND available_quantity>0";

    private static final String RETURN_BOOK_SQL =
            "UPDATE books SET available_quantity=available_quantity+1, " +
                    "is_borrowable=TRUE, update_time=? WHERE isbn=?";

    /**
     * 插入图书
     */
    @Override
    public boolean insert(Book book) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(INSERT_SQL);

            stmt.setString(1, book.getIsbn());
            stmt.setString(2, book.getTitle());
            stmt.setString(3, book.getAuthor());
            stmt.setString(4, book.getPublisher());
            stmt.setBigDecimal(5, book.getPrice());
            stmt.setInt(6, book.getTotalQuantity());
            stmt.setInt(7, book.getAvailableQuantity());
            stmt.setBoolean(8, book.isBorrowable());
            stmt.setString(9, book.getCategory());
            stmt.setString(10, book.getDescription());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    /**
     * 根据ISBN删除图书
     */
    @Override
    public boolean deleteById(String isbn) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(DELETE_SQL);
            stmt.setString(1, isbn);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    /**
     * 更新图书信息
     */
    @Override
    public boolean update(Book book) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(UPDATE_SQL);

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getPublisher());
            stmt.setBigDecimal(4, book.getPrice());
            stmt.setInt(5, book.getTotalQuantity());
            stmt.setInt(6, book.getAvailableQuantity());
            stmt.setBoolean(7, book.isBorrowable());
            stmt.setString(8, book.getCategory());
            stmt.setString(9, book.getDescription());
            stmt.setObject(10, LocalDateTime.now());
            stmt.setString(11, book.getIsbn());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    /**
     * 根据ISBN查询图书
     */
    @Override
    public Book findById(String isbn) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_BY_ID_SQL);
            stmt.setString(1, isbn);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return extractBook(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return null;
    }

    /**
     * 查询所有图书
     */
    @Override
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_ALL_SQL);
            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 统计图书总数
     */
    @Override
    public int count() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(COUNT_SQL);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return 0;
    }

    /**
     * 检查图书是否存在
     */
    @Override
    public boolean exists(String isbn) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(EXISTS_SQL);
            stmt.setString(1, isbn);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return false;
    }

    /**
     * 根据书名模糊查询
     */
    @Override
    public List<Book> findByTitle(String title) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_TITLE_SQL);
            stmt.setString(1, "%" + title + "%");
            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 根据作者查询
     */
    @Override
    public List<Book> findByAuthor(String author) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_AUTHOR_SQL);
            stmt.setString(1, "%" + author + "%");
            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 根据出版社查询
     */
    @Override
    public List<Book> findByPublisher(String publisher) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_PUBLISHER_SQL);
            stmt.setString(1, "%" + publisher + "%");
            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 根据分类查询
     */
    @Override
    public List<Book> findByCategory(String category) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_CATEGORY_SQL);
            stmt.setString(1, category);
            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 查询所有可借的图书
     */
    @Override
    public List<Book> findBorrowableBooks() {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(FIND_BORROWABLE_SQL);
            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 查询库存不足的图书
     */
    @Override
    public List<Book> findLowStockBooks(int threshold) {
        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(FIND_LOW_STOCK_SQL);
            stmt.setInt(1, threshold);
            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 多条件组合查询
     */
    @Override
    public List<Book> findByConditions(String title, String author, String category) {
        StringBuilder sql = new StringBuilder("SELECT * FROM books WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (title != null && !title.trim().isEmpty()) {
            sql.append(" AND book_title LIKE ?");
            params.add("%" + title + "%");
        }

        if (author != null && !author.trim().isEmpty()) {
            sql.append(" AND author LIKE ?");
            params.add("%" + author + "%");
        }

        if (category != null && !category.trim().isEmpty()) {
            sql.append(" AND category=?");
            params.add(category);
        }

        List<Book> books = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            rs = stmt.executeQuery();

            while (rs.next()) {
                books.add(extractBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return books;
    }

    /**
     * 更新图书库存
     */
    @Override
    public boolean updateStock(String isbn, int quantity) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(UPDATE_STOCK_SQL);

            stmt.setInt(1, quantity);
            stmt.setInt(2, quantity);
            stmt.setObject(3, LocalDateTime.now());
            stmt.setString(4, isbn);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    /**
     * 借出图书
     */
    @Override
    public boolean borrowBook(String isbn) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(BORROW_BOOK_SQL);

            stmt.setObject(1, LocalDateTime.now());
            stmt.setString(2, isbn);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    /**
     * 归还图书
     */
    @Override
    public boolean returnBook(String isbn) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(RETURN_BOOK_SQL);

            stmt.setObject(1, LocalDateTime.now());
            stmt.setString(2, isbn);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    /**
     * 从ResultSet中提取Book对象
     * 辅助方法，避免重复代码
     *
     * @param rs ResultSet
     * @return Book对象
     * @throws SQLException 数据库异常
     */
    private Book extractBook(ResultSet rs) throws SQLException {
        Book book = new Book();

        book.setIsbn(rs.getString("isbn"));
        book.setTitle(rs.getString("book_title"));
        book.setAuthor(rs.getString("author"));
        book.setPublisher(rs.getString("publisher"));
        book.setPrice(rs.getBigDecimal("price"));
        book.setTotalQuantity(rs.getInt("total_quantity"));
        book.setAvailableQuantity(rs.getInt("available_quantity"));
        book.setBorrowable(rs.getBoolean("is_borrowable"));
        book.setCategory(rs.getString("category"));
        book.setDescription(rs.getString("description"));

        return book;
    }
}

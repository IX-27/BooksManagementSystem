package com.bookstore.dao.impl;

import com.bookstore.dao.ReaderDAO;
import com.bookstore.entity.Reader;
import com.bookstore.entity.Reader.ReaderType;
import com.bookstore.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 类：ReaderDAOImpl（读者数据访问实现类）
 * 实现ReaderDAO接口，提供读者的数据库操作
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class ReaderDAOImpl implements ReaderDAO {

    private static final String INSERT_SQL =
            "INSERT INTO readers (reader_id, reader_name, reader_type, " +
                    "borrowed_count, max_borrow_count, email, phone) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL =
            "UPDATE readers SET reader_name=?, reader_type=?, borrowed_count=?, " +
                    "max_borrow_count=?, email=?, phone=?, update_time=? WHERE reader_id=?";

    private static final String DELETE_SQL =
            "DELETE FROM readers WHERE reader_id=?";

    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM readers WHERE reader_id=?";

    private static final String SELECT_ALL_SQL =
            "SELECT * FROM readers ORDER BY create_time DESC";

    private static final String COUNT_SQL =
            "SELECT COUNT(*) FROM readers";

    private static final String EXISTS_SQL =
            "SELECT COUNT(*) FROM readers WHERE reader_id=?";

    private static final String SEARCH_BY_NAME_SQL =
            "SELECT * FROM readers WHERE reader_name LIKE ?";

    private static final String SEARCH_BY_TYPE_SQL =
            "SELECT * FROM readers WHERE reader_type=?";

    private static final String SEARCH_BY_PHONE_SQL =
            "SELECT * FROM readers WHERE phone=?";

    private static final String SEARCH_BY_EMAIL_SQL =
            "SELECT * FROM readers WHERE email=?";

    private static final String UPDATE_BORROWED_COUNT_SQL =
            "UPDATE readers SET borrowed_count=borrowed_count+? WHERE reader_id=?";

    private static final String CAN_BORROW_SQL =
            "SELECT borrowed_count < max_borrow_count FROM readers WHERE reader_id=?";

    @Override
    public boolean insert(Reader reader) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(INSERT_SQL);

            stmt.setString(1, reader.getReaderId());
            stmt.setString(2, reader.getName());
            stmt.setString(3, reader.getReaderType().name());
            stmt.setInt(4, reader.getBorrowedCount());
            stmt.setInt(5, reader.getMaxBorrowCount());
            stmt.setString(6, reader.getEmail());
            stmt.setString(7, reader.getPhone());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public boolean deleteById(String readerId) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(DELETE_SQL);
            stmt.setString(1, readerId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public boolean update(Reader reader) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(UPDATE_SQL);

            stmt.setString(1, reader.getName());
            stmt.setString(2, reader.getReaderType().name());
            stmt.setInt(3, reader.getBorrowedCount());
            stmt.setInt(4, reader.getMaxBorrowCount());
            stmt.setString(5, reader.getEmail());
            stmt.setString(6, reader.getPhone());
            stmt.setObject(7, java.time.LocalDateTime.now());
            stmt.setString(8, reader.getReaderId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public Reader findById(String readerId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_BY_ID_SQL);
            stmt.setString(1, readerId);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return extractReader(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return null;
    }

    @Override
    public List<Reader> findAll() {
        List<Reader> readers = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_ALL_SQL);
            rs = stmt.executeQuery();

            while (rs.next()) {
                readers.add(extractReader(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return readers;
    }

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

    @Override
    public boolean exists(String readerId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(EXISTS_SQL);
            stmt.setString(1, readerId);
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

    @Override
    public List<Reader> findByName(String name) {
        List<Reader> readers = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_NAME_SQL);
            stmt.setString(1, "%" + name + "%");
            rs = stmt.executeQuery();

            while (rs.next()) {
                readers.add(extractReader(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return readers;
    }

    @Override
    public List<Reader> findByType(ReaderType type) {
        List<Reader> readers = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_TYPE_SQL);
            stmt.setString(1, type.name());
            rs = stmt.executeQuery();

            while (rs.next()) {
                readers.add(extractReader(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return readers;
    }

    @Override
    public Reader findByPhone(String phone) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_PHONE_SQL);
            stmt.setString(1, phone);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return extractReader(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return null;
    }

    @Override
    public Reader findByEmail(String email) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SEARCH_BY_EMAIL_SQL);
            stmt.setString(1, email);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return extractReader(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return null;
    }

    @Override
    public List<Reader> findBorrowingReaders() {
        List<Reader> readers = new ArrayList<>();
        String sql = "SELECT DISTINCT r.* FROM readers r " +
                     "INNER JOIN borrow_records br ON r.reader_id = br.reader_id " +
                     "WHERE br.record_status = 'BORROWED' OR br.record_status = 'OVERDUE'";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                readers.add(extractReader(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return readers;
    }

    @Override
    public List<Reader> findMaxBorrowedReaders() {
        List<Reader> readers = new ArrayList<>();
        String sql = "SELECT * FROM readers WHERE borrowed_count >= max_borrow_count";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                readers.add(extractReader(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return readers;
    }

    @Override
    public List<Reader> findOverdueReaders() {
        List<Reader> readers = new ArrayList<>();
        String sql = "SELECT DISTINCT r.* FROM readers r " +
                     "INNER JOIN borrow_records br ON r.reader_id = br.reader_id " +
                     "WHERE br.record_status = 'OVERDUE'";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                readers.add(extractReader(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return readers;
    }

    @Override
    public boolean updateBorrowedCount(String readerId, int delta) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(UPDATE_BORROWED_COUNT_SQL);

            stmt.setInt(1, delta);
            stmt.setString(2, readerId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public boolean canBorrow(String readerId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(CAN_BORROW_SQL);
            stmt.setString(1, readerId);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getBoolean(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return false;
    }

    /**
     * 从ResultSet中提取Reader对象
     *
     * @param rs ResultSet
     * @return Reader对象
     * @throws SQLException 数据库异常
     */
    private Reader extractReader(ResultSet rs) throws SQLException {
        Reader reader = new Reader();

        reader.setReaderId(rs.getString("reader_id"));
        reader.setName(rs.getString("reader_name"));
        reader.setReaderType(ReaderType.valueOf(rs.getString("reader_type")));
        reader.setBorrowedCount(rs.getInt("borrowed_count"));
        reader.setMaxBorrowCount(rs.getInt("max_borrow_count"));
        reader.setEmail(rs.getString("email"));
        reader.setPhone(rs.getString("phone"));

        return reader;
    }
}

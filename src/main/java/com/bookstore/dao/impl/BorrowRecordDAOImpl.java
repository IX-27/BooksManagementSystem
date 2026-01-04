package com.bookstore.dao.impl;

import com.bookstore.dao.BorrowRecordDAO;
import com.bookstore.entity.BorrowRecord;
import com.bookstore.entity.BorrowRecord.RecordStatus;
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
 * 类：BorrowRecordDAOImpl（借阅记录数据访问实现类）
 * 实现BorrowRecordDAO接口，提供借阅记录的数据库操作
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class BorrowRecordDAOImpl implements BorrowRecordDAO {

    private static final String INSERT_SQL =
            "INSERT INTO borrow_records (reader_id, isbn, borrow_date, due_date, " +
                    "record_status, fine, remark) VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL =
            "UPDATE borrow_records SET reader_id=?, isbn=?, borrow_date=?, due_date=?, " +
                    "return_date=?, record_status=?, fine=?, remark=?, update_time=? WHERE record_id=?";

    private static final String DELETE_SQL =
            "DELETE FROM borrow_records WHERE record_id=?";

    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM borrow_records WHERE record_id=?";

    private static final String SELECT_ALL_SQL =
            "SELECT * FROM borrow_records ORDER BY borrow_date DESC";

    private static final String COUNT_SQL =
            "SELECT COUNT(*) FROM borrow_records";

    private static final String EXISTS_SQL =
            "SELECT COUNT(*) FROM borrow_records WHERE record_id=?";

    private static final String SELECT_BY_READER_SQL =
            "SELECT * FROM borrow_records WHERE reader_id=? ORDER BY borrow_date DESC";

    private static final String SELECT_BY_ISBN_SQL =
            "SELECT * FROM borrow_records WHERE isbn=? ORDER BY borrow_date DESC";

    private static final String SELECT_BY_STATUS_SQL =
            "SELECT * FROM borrow_records WHERE record_status=? ORDER BY borrow_date DESC";

    private static final String SELECT_CURRENT_BY_READER_SQL =
            "SELECT * FROM borrow_records WHERE reader_id=? " +
                    "AND (record_status='BORROWED' OR record_status='OVERDUE') " +
                    "ORDER BY borrow_date DESC";

    private static final String SELECT_OVERDUE_SQL =
            "SELECT * FROM borrow_records WHERE record_status='OVERDUE' " +
                    "OR (record_status='BORROWED' AND due_date < NOW())";

    private static final String COUNT_CURRENT_BORROWS_SQL =
            "SELECT COUNT(*) FROM borrow_records WHERE reader_id=? " +
                    "AND (record_status='BORROWED' OR record_status='OVERDUE')";

    private static final String COUNT_TOTAL_BORROWS_SQL =
            "SELECT COUNT(*) FROM borrow_records WHERE reader_id=?";

    private static final String COUNT_BOOK_BORROWS_SQL =
            "SELECT COUNT(*) FROM borrow_records WHERE isbn=? " +
                    "AND (record_status='BORROWED' OR record_status='OVERDUE')";

    private static final String UPDATE_STATUS_SQL =
            "UPDATE borrow_records SET record_status=?, update_time=? WHERE record_id=?";

    private static final String RETURN_BOOK_SQL =
            "UPDATE borrow_records SET return_date=?, record_status='RETURNED', " +
                    "fine=?, update_time=? WHERE record_id=?";

    private static final String UPDATE_OVERDUE_SQL =
            "UPDATE borrow_records SET record_status='OVERDUE', update_time=? " +
                    "WHERE record_status='BORROWED' AND due_date < NOW()";

    @Override
    public boolean insert(BorrowRecord record) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(INSERT_SQL);

            stmt.setString(1, record.getReaderId());
            stmt.setString(2, record.getIsbn());
            stmt.setObject(3, record.getBorrowDate());
            stmt.setObject(4, record.getDueDate());
            stmt.setString(5, record.getStatus().name());
            stmt.setBigDecimal(6, record.getFine());
            stmt.setString(7, record.getRemark());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public boolean deleteById(Integer recordId) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(DELETE_SQL);
            stmt.setInt(1, recordId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public boolean update(BorrowRecord record) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(UPDATE_SQL);

            stmt.setString(1, record.getReaderId());
            stmt.setString(2, record.getIsbn());
            stmt.setObject(3, record.getBorrowDate());
            stmt.setObject(4, record.getDueDate());
            stmt.setObject(5, record.getReturnDate());
            stmt.setString(6, record.getStatus().name());
            stmt.setBigDecimal(7, record.getFine());
            stmt.setString(8, record.getRemark());
            stmt.setObject(9, LocalDateTime.now());
            stmt.setInt(10, record.getRecordId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public BorrowRecord findById(Integer recordId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_BY_ID_SQL);
            stmt.setInt(1, recordId);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return extractRecord(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return null;
    }

    @Override
    public List<BorrowRecord> findAll() {
        List<BorrowRecord> records = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_ALL_SQL);
            rs = stmt.executeQuery();

            while (rs.next()) {
                records.add(extractRecord(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return records;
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
    public boolean exists(Integer recordId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(EXISTS_SQL);
            stmt.setInt(1, recordId);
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
    public List<BorrowRecord> findByReaderId(String readerId) {
        List<BorrowRecord> records = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_BY_READER_SQL);
            stmt.setString(1, readerId);
            rs = stmt.executeQuery();

            while (rs.next()) {
                records.add(extractRecord(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return records;
    }

    @Override
    public List<BorrowRecord> findByIsbn(String isbn) {
        List<BorrowRecord> records = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_BY_ISBN_SQL);
            stmt.setString(1, isbn);
            rs = stmt.executeQuery();

            while (rs.next()) {
                records.add(extractRecord(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return records;
    }

    @Override
    public List<BorrowRecord> findByStatus(RecordStatus status) {
        List<BorrowRecord> records = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_BY_STATUS_SQL);
            stmt.setString(1, status.name());
            rs = stmt.executeQuery();

            while (rs.next()) {
                records.add(extractRecord(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return records;
    }

    @Override
    public List<BorrowRecord> findCurrentBorrowsByReader(String readerId) {
        List<BorrowRecord> records = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_CURRENT_BY_READER_SQL);
            stmt.setString(1, readerId);
            rs = stmt.executeQuery();

            while (rs.next()) {
                records.add(extractRecord(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return records;
    }

    @Override
    public List<BorrowRecord> findHistoryByReader(String readerId) {
        // 与findByReaderId相同，返回所有记录
        return findByReaderId(readerId);
    }

    @Override
    public List<BorrowRecord> findOverdueRecords() {
        List<BorrowRecord> records = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(SELECT_OVERDUE_SQL);
            rs = stmt.executeQuery();

            while (rs.next()) {
                records.add(extractRecord(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, stmt, rs);
        }

        return records;
    }

    @Override
    public List<BorrowRecord> findOverdueByReader(String readerId) {
        List<BorrowRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM borrow_records WHERE reader_id=? " +
                     "AND (record_status='OVERDUE' OR " +
                     "(record_status='BORROWED' AND due_date < NOW()))";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, readerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    records.add(extractRecord(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    @Override
    public List<BorrowRecord> findCurrentBorrowsByBook(String isbn) {
        List<BorrowRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM borrow_records WHERE isbn=? " +
                     "AND (record_status='BORROWED' OR record_status='OVERDUE')";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, isbn);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    records.add(extractRecord(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    @Override
    public BorrowRecord findActiveRecord(String readerId, String isbn) {
        String sql = "SELECT * FROM borrow_records WHERE reader_id=? AND isbn=? " +
                     "AND (record_status='BORROWED' OR record_status='OVERDUE')";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, readerId);
            stmt.setString(2, isbn);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractRecord(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public int countCurrentBorrows(String readerId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(COUNT_CURRENT_BORROWS_SQL);
            stmt.setString(1, readerId);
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
    public int countTotalBorrows(String readerId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(COUNT_TOTAL_BORROWS_SQL);
            stmt.setString(1, readerId);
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
    public int countCurrentBorrowsByBook(String isbn) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(COUNT_BOOK_BORROWS_SQL);
            stmt.setString(1, isbn);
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
    public boolean updateStatus(int recordId, RecordStatus status) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(UPDATE_STATUS_SQL);

            stmt.setString(1, status.name());
            stmt.setObject(2, LocalDateTime.now());
            stmt.setInt(3, recordId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public boolean returnBook(int recordId) {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(RETURN_BOOK_SQL);

            stmt.setObject(1, LocalDateTime.now());
            stmt.setBigDecimal(2, BigDecimal.ZERO);
            stmt.setObject(3, LocalDateTime.now());
            stmt.setInt(4, recordId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.closeAll(conn, stmt, null);
        }
    }

    @Override
    public int updateOverdueStatus() {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(UPDATE_OVERDUE_SQL)) {

            stmt.setObject(1, LocalDateTime.now());
            return stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 从ResultSet中提取BorrowRecord对象
     *
     * @param rs ResultSet
     * @return BorrowRecord对象
     * @throws SQLException 数据库异常
     */
    private BorrowRecord extractRecord(ResultSet rs) throws SQLException {
        BorrowRecord record = new BorrowRecord();

        record.setRecordId(rs.getInt("record_id"));
        record.setReaderId(rs.getString("reader_id"));
        record.setIsbn(rs.getString("isbn"));

        // 处理时间字段
        java.sql.Timestamp borrowDate = rs.getTimestamp("borrow_date");
        if (borrowDate != null) {
            record.setBorrowDate(borrowDate.toLocalDateTime());
        }

        java.sql.Timestamp dueDate = rs.getTimestamp("due_date");
        if (dueDate != null) {
            record.setDueDate(dueDate.toLocalDateTime());
        }

        java.sql.Timestamp returnDate = rs.getTimestamp("return_date");
        if (returnDate != null) {
            record.setReturnDate(returnDate.toLocalDateTime());
        }

        record.setStatus(RecordStatus.valueOf(rs.getString("record_status")));
        record.setFine(rs.getBigDecimal("fine"));
        record.setRemark(rs.getString("remark"));

        return record;
    }
}

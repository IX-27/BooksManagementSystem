package com.bookstore.service;

import com.bookstore.dao.BookDAO;
import com.bookstore.dao.BorrowRecordDAO;
import com.bookstore.dao.ReaderDAO;
import com.bookstore.dao.impl.BookDAOImpl;
import com.bookstore.dao.impl.BorrowRecordDAOImpl;
import com.bookstore.dao.impl.ReaderDAOImpl;
import com.bookstore.entity.Book;
import com.bookstore.entity.BorrowRecord;
import com.bookstore.entity.Reader;
import com.bookstore.entity.Reader.ReaderType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 类：BorrowService（借阅服务类）
 * 提供借书和还书的核心业务逻辑
 * 体现面向对象的封装特性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class BorrowService {

    // 数据访问对象
    private final BookDAO bookDAO;
    private final ReaderDAO readerDAO;
    private final BorrowRecordDAO recordDAO;

    /**
     * 构造方法：初始化DAO对象
     */
    public BorrowService() {
        this.bookDAO = new BookDAOImpl();
        this.readerDAO = new ReaderDAOImpl();
        this.recordDAO = new BorrowRecordDAOImpl();
    }

    /**
     * 构造方法：依赖注入（用于测试）
     *
     * @param bookDAO  图书DAO
     * @param readerDAO 读者DAO
     * @param recordDAO 借阅记录DAO
     */
    public BorrowService(BookDAO bookDAO, ReaderDAO readerDAO, BorrowRecordDAO recordDAO) {
        this.bookDAO = bookDAO;
        this.readerDAO = readerDAO;
        this.recordDAO = recordDAO;
    }

    /**
     * 借书操作
     * 核心业务流程：
     * 1. 验证读者是否存在
     * 2. 验证读者是否可以借书（未达上限）
     * 3. 验证图书是否存在且可借
     * 4. 创建借阅记录
     * 5. 更新读者和图书状态
     *
     * @param readerId 读者ID
     * @param isbn     图书ISBN
     * @return 操作结果消息
     */
    public String borrowBook(String readerId, String isbn) {
        // 1. 验证读者
        Reader reader = readerDAO.findById(readerId);
        if (reader == null) {
            return "借书失败：读者不存在";
        }

        // 2. 验证读者借阅权限
        if (!reader.canBorrow()) {
            return String.format("借书失败：读者已达到最大借阅数量（%d/%d）",
                    reader.getBorrowedCount(), reader.getMaxBorrowCount());
        }

        // 3. 验证图书
        Book book = bookDAO.findById(isbn);
        if (book == null) {
            return "借书失败：图书不存在";
        }

        if (!book.isBorrowable() || book.getAvailableQuantity() <= 0) {
            return "借书失败：图书暂无可借库存";
        }

        // 4. 检查是否已经借阅了该图书
        BorrowRecord existingRecord = recordDAO.findActiveRecord(readerId, isbn);
        if (existingRecord != null) {
            return "借书失败：该读者已借阅此书，尚未归还";
        }

        // 5. 创建借阅记录
        LocalDateTime borrowDate = LocalDateTime.now();
        LocalDateTime dueDate = calculateDueDate(reader.getReaderType());

        BorrowRecord record = new BorrowRecord(readerId, isbn, borrowDate, dueDate);

        // 6. 更新数据库
        try {
            // 插入借阅记录
            if (!recordDAO.insert(record)) {
                return "借书失败：创建借阅记录失败";
            }

            // 更新读者借阅数量
            readerDAO.updateBorrowedCount(readerId, 1);

            // 更新图书可借数量
            bookDAO.borrowBook(isbn);

            return String.format("借书成功！应还日期：%s，剩余可借：%d本",
                    dueDate.toLocalDate(), reader.getRemainingBorrowCount() - 1);

        } catch (Exception e) {
            e.printStackTrace();
            return "借书失败：系统错误";
        }
    }

    /**
     * 还书操作
     * 核心业务流程：
     * 1. 查找借阅记录
     * 2. 验证记录状态
     * 3. 计算是否超期及罚金
     * 4. 更新记录状态
     * 5. 更新读者和图书状态
     *
     * @param recordId 借阅记录ID
     * @return 操作结果消息
     */
    public String returnBook(int recordId) {
        // 1. 查找借阅记录
        BorrowRecord record = recordDAO.findById(recordId);
        if (record == null) {
            return "还书失败：借阅记录不存在";
        }

        // 2. 验证记录状态
        if (record.getStatus() == BorrowRecord.RecordStatus.RETURNED) {
            return "还书失败：该图书已归还";
        }

        String readerId = record.getReaderId();
        String isbn = record.getIsbn();

        // 3. 计算罚金
        LocalDateTime returnDate = LocalDateTime.now();
        BigDecimal fine = BigDecimal.ZERO;

        if (returnDate.isAfter(record.getDueDate())) {
            long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(
                    record.getDueDate(), returnDate);
            fine = BigDecimal.valueOf(overdueDays * 0.5); // 每天0.5元
        }

        // 4. 更新数据库
        try {
            // 更新借阅记录
            record.setReturnDate(returnDate);
            record.setStatus(BorrowRecord.RecordStatus.RETURNED);
            record.setFine(fine);

            if (!recordDAO.update(record)) {
                return "还书失败：更新借阅记录失败";
            }

            // 更新读者借阅数量
            readerDAO.updateBorrowedCount(readerId, -1);

            // 更新图书可借数量
            bookDAO.returnBook(isbn);

            // 5. 返回结果
            if (fine.compareTo(BigDecimal.ZERO) > 0) {
                return String.format("还书成功！超期罚金：%.2f元", fine);
            } else {
                return "还书成功！";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "还书失败：系统错误";
        }
    }

    /**
     * 根据读者ID和图书ISBN还书
     *
     * @param readerId 读者ID
     * @param isbn     图书ISBN
     * @return 操作结果消息
     */
    public String returnBook(String readerId, String isbn) {
        BorrowRecord record = recordDAO.findActiveRecord(readerId, isbn);
        if (record == null) {
            return "还书失败：未找到有效的借阅记录";
        }
        return returnBook(record.getRecordId());
    }

    /**
     * 续借图书
     *
     * @param recordId 借阅记录ID
     * @return 操作结果消息
     */
    public String renewBook(int recordId) {
        BorrowRecord record = recordDAO.findById(recordId);
        if (record == null) {
            return "续借失败：借阅记录不存在";
        }

        if (record.getStatus() == BorrowRecord.RecordStatus.RETURNED) {
            return "续借失败：该图书已归还";
        }

        if (record.getStatus() == BorrowRecord.RecordStatus.OVERDUE) {
            return "续借失败：图书已超期，请先归还并缴纳罚金";
        }

        // 获取读者类型以计算新的应还日期
        Reader reader = readerDAO.findById(record.getReaderId());
        if (reader == null) {
            return "续借失败：读者信息不存在";
        }

        // 延长应还日期
        LocalDateTime newDueDate = record.getDueDate()
                .plusDays(reader.getBorrowDays());

        record.setDueDate(newDueDate);

        if (recordDAO.update(record)) {
            return String.format("续借成功！新的应还日期：%s", newDueDate.toLocalDate());
        } else {
            return "续借失败：系统错误";
        }
    }

    /**
     * 获取读者的当前借阅记录
     *
     * @param readerId 读者ID
     * @return 借阅记录列表
     */
    public List<BorrowRecord> getCurrentBorrows(String readerId) {
        return recordDAO.findCurrentBorrowsByReader(readerId);
    }

    /**
     * 获取读者的借阅历史
     *
     * @param readerId 读者ID
     * @return 借阅记录列表
     */
    public List<BorrowRecord> getBorrowHistory(String readerId) {
        return recordDAO.findByReaderId(readerId);
    }

    /**
     * 获取所有超期记录
     *
     * @return 超期记录列表
     */
    public List<BorrowRecord> getOverdueRecords() {
        return recordDAO.findOverdueRecords();
    }

    /**
     * 检查并更新超期状态
     *
     * @return 更新的记录数
     */
    public int updateOverdueStatus() {
        return recordDAO.updateOverdueStatus();
    }

    /**
     * 计算应还日期
     * 根据读者类型确定借阅期限
     * 体现多态特性：不同类型的读者有不同的借阅期限
     *
     * @param readerType 读者类型
     * @return 应还日期
     */
    private LocalDateTime calculateDueDate(ReaderType readerType) {
        int borrowDays;

        // 使用switch体现对不同类型读者的不同处理
        switch (readerType) {
            case UNDERGRADUATE:
                borrowDays = 30; // 本科生30天
                break;
            case GRADUATE:
                borrowDays = 60; // 研究生60天
                break;
            case TEACHER:
                borrowDays = 90; // 教师90天
                break;
            default:
                borrowDays = 30;
        }

        return LocalDateTime.now().plusDays(borrowDays);
    }

    /**
     * 获取借阅统计信息
     *
     * @param readerId 读者ID
     * @return 统计信息字符串
     */
    public String getBorrowStatistics(String readerId) {
        Reader reader = readerDAO.findById(readerId);
        if (reader == null) {
            return "读者不存在";
        }

        int currentBorrows = recordDAO.countCurrentBorrows(readerId);
        int totalBorrows = recordDAO.countTotalBorrows(readerId);

        return String.format(
                "读者：%s (%s)\n" +
                "当前借阅：%d/%d 本\n" +
                "历史借阅总数：%d 本\n" +
                "剩余可借：%d 本",
                reader.getName(),
                reader.getReaderType().getDescription(),
                currentBorrows,
                reader.getMaxBorrowCount(),
                totalBorrows,
                reader.getRemainingBorrowCount()
        );
    }

    /**
     * 批量还书
     *
     * @param readerId 读者ID
     * @return 还书结果汇总
     */
    public String returnAllBooks(String readerId) {
        List<BorrowRecord> records = recordDAO.findCurrentBorrowsByReader(readerId);
        if (records.isEmpty()) {
            return "该读者没有需要归还的图书";
        }

        int successCount = 0;
        BigDecimal totalFine = BigDecimal.ZERO;
        StringBuilder result = new StringBuilder();

        for (BorrowRecord record : records) {
            String msg = returnBook(record.getRecordId());
            if (msg.startsWith("还书成功")) {
                successCount++;
                totalFine = totalFine.add(record.getFine());
            }
            result.append(msg).append("\n");
        }

        result.insert(0, String.format(
                "批量还书完成！成功：%d/%d，总罚金：%.2f元\n",
                successCount, records.size(), totalFine));

        return result.toString();
    }
}

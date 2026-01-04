package com.bookstore.dao;

import com.bookstore.entity.BorrowRecord;
import com.bookstore.entity.BorrowRecord.RecordStatus;

import java.util.List;

/**
 * 接口：BorrowRecordDAO（借阅记录数据访问接口）
 * 继承BaseDAO接口，添加借阅记录特有的查询方法
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public interface BorrowRecordDAO extends BaseDAO<BorrowRecord, Integer> {

    /**
     * 根据读者ID查询借阅记录
     *
     * @param readerId 读者ID
     * @return 借阅记录列表
     */
    List<BorrowRecord> findByReaderId(String readerId);

    /**
     * 根据图书ISBN查询借阅记录
     *
     * @param isbn 图书ISBN
     * @return 借阅记录列表
     */
    List<BorrowRecord> findByIsbn(String isbn);

    /**
     * 根据状态查询借阅记录
     *
     * @param status 借阅状态
     * @return 借阅记录列表
     */
    List<BorrowRecord> findByStatus(RecordStatus status);

    /**
     * 查询读者的当前借阅记录（未归还）
     *
     * @param readerId 读者ID
     * @return 借阅记录列表
     */
    List<BorrowRecord> findCurrentBorrowsByReader(String readerId);

    /**
     * 查询读者的历史借阅记录（包括已归还）
     *
     * @param readerId 读者ID
     * @return 借阅记录列表
     */
    List<BorrowRecord> findHistoryByReader(String readerId);

    /**
     * 查询所有超期未还的记录
     *
     * @return 借阅记录列表
     */
    List<BorrowRecord> findOverdueRecords();

    /**
     * 查询某读者的超期记录
     *
     * @param readerId 读者ID
     * @return 借阅记录列表
     */
    List<BorrowRecord> findOverdueByReader(String readerId);

    /**
     * 查询某图书的当前借阅者
     *
     * @param isbn 图书ISBN
     * @return 借阅记录列表
     */
    List<BorrowRecord> findCurrentBorrowsByBook(String isbn);

    /**
     * 检查读者是否借阅了某本图书
     *
     * @param readerId 读者ID
     * @param isbn     图书ISBN
     * @return 借阅记录，未借阅返回null
     */
    BorrowRecord findActiveRecord(String readerId, String isbn);

    /**
     * 统计读者当前借阅数量
     *
     * @param readerId 读者ID
     * @return 当前借阅数量
     */
    int countCurrentBorrows(String readerId);

    /**
     * 统计读者历史借阅总数
     *
     * @param readerId 读者ID
     * @return 历史借阅总数
     */
    int countTotalBorrows(String readerId);

    /**
     * 统计某图书当前借出数量
     *
     * @param isbn 图书ISBN
     * @return 当前借出数量
     */
    int countCurrentBorrowsByBook(String isbn);

    /**
     * 更新借阅记录状态
     *
     * @param recordId 记录ID
     * @param status   新状态
     * @return 是否更新成功
     */
    boolean updateStatus(int recordId, RecordStatus status);

    /**
     * 归还图书
     * 更新借阅记录的归还日期和状态
     *
     * @param recordId 记录ID
     * @return 是否归还成功
     */
    boolean returnBook(int recordId);

    /**
     * 批量更新超期状态
     * 将所有应还日期已到且未归还的记录状态更新为OVERDUE
     *
     * @return 更新的记录数
     */
    int updateOverdueStatus();
}

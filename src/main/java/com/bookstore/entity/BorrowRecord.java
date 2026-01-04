package com.bookstore.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * 类：BorrowRecord（借阅记录）
 * 连接读者和图书的关键业务实体
 * 记录借阅和归还的完整信息
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class BorrowRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录ID（自增主键）
     */
    private int recordId;

    /**
     * 关联的读者ID
     */
    private String readerId;

    /**
     * 关联的图书ISBN
     */
    private String isbn;

    /**
     * 借出日期
     */
    private LocalDateTime borrowDate;

    /**
     * 应还日期
     */
    private LocalDateTime dueDate;

    /**
     * 实际归还日期
     */
    private LocalDateTime returnDate;

    /**
     * 借阅状态
     */
    private RecordStatus status;

    /**
     * 罚金
     */
    private BigDecimal fine;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 枚举：借阅记录状态
     */
    public enum RecordStatus {
        /**
         * 在借中
         */
        BORROWED("在借"),

        /**
         * 已归还
         */
        RETURNED("已还"),

        /**
         * 已超期
         */
        OVERDUE("超期");

        private final String description;

        RecordStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    /**
     * 无参构造方法
     */
    public BorrowRecord() {
        this.status = RecordStatus.BORROWED;
        this.fine = BigDecimal.ZERO;
    }

    /**
     * 重载构造方法：创建新的借阅记录
     *
     * @param readerId 读者ID
     * @param isbn     图书ISBN
     * @param borrowDate 借出日期
     * @param dueDate   应还日期
     */
    public BorrowRecord(String readerId, String isbn,
                        LocalDateTime borrowDate, LocalDateTime dueDate) {
        this();
        this.readerId = readerId;
        this.isbn = isbn;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.status = RecordStatus.BORROWED;
    }

    /**
     * 重载构造方法：包含完整信息
     *
     * @param recordId  记录ID
     * @param readerId  读者ID
     * @param isbn      图书ISBN
     * @param borrowDate 借出日期
     * @param dueDate    应还日期
     * @param returnDate 归还日期
     * @param status     状态
     * @param fine       罚金
     */
    public BorrowRecord(int recordId, String readerId, String isbn,
                        LocalDateTime borrowDate, LocalDateTime dueDate,
                        LocalDateTime returnDate, RecordStatus status, BigDecimal fine) {
        this.recordId = recordId;
        this.readerId = readerId;
        this.isbn = isbn;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
        this.fine = fine != null ? fine : BigDecimal.ZERO;
    }

    /**
     * 更新记录状态
     * 根据日期自动判断是否超期
     */
    public void updateStatus() {
        if (this.status == RecordStatus.RETURNED) {
            return; // 已归还的记录不再更新状态
        }

        LocalDateTime now = LocalDateTime.now();
        if (this.status == RecordStatus.BORROWED && now.isAfter(this.dueDate)) {
            this.status = RecordStatus.OVERDUE;
        }
    }

    /**
     * 归还图书
     * 设置归还日期并计算罚金
     *
     * @return 罚金金额
     */
    public BigDecimal returnBook() {
        if (this.status == RecordStatus.RETURNED) {
            return BigDecimal.ZERO;
        }

        this.returnDate = LocalDateTime.now();
        this.status = RecordStatus.RETURNED;

        // 计算罚金：超期每天0.5元
        if (this.returnDate.isAfter(this.dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(this.dueDate, this.returnDate);
            this.fine = BigDecimal.valueOf(overdueDays * 0.5);
        } else {
            this.fine = BigDecimal.ZERO;
        }

        return this.fine;
    }

    /**
     * 计算超期天数
     *
     * @return 超期天数（未超期返回0）
     */
    public long getOverdueDays() {
        if (this.status == RecordStatus.RETURNED) {
            if (this.returnDate != null && this.returnDate.isAfter(this.dueDate)) {
                return ChronoUnit.DAYS.between(this.dueDate, this.returnDate);
            }
        } else if (this.status == RecordStatus.OVERDUE) {
            return ChronoUnit.DAYS.between(this.dueDate, LocalDateTime.now());
        }
        return 0;
    }

    /**
     * 计算罚金（不改变记录状态）
     *
     * @return 罚金金额
     */
    public BigDecimal calculateFine() {
        long overdueDays = getOverdueDays();
        return BigDecimal.valueOf(overdueDays * 0.5);
    }

    /**
     * 检查是否超期
     *
     * @return 是否超期
     */
    public boolean isOverdue() {
        if (this.status == RecordStatus.RETURNED) {
            return this.returnDate != null && this.returnDate.isAfter(this.dueDate);
        }
        return this.status == RecordStatus.OVERDUE ||
               (this.status == RecordStatus.BORROWED && LocalDateTime.now().isAfter(this.dueDate));
    }

    /**
     * 获取借阅天数
     *
     * @return 借阅天数
     */
    public long getBorrowDays() {
        LocalDateTime end = this.returnDate != null ? this.returnDate : LocalDateTime.now();
        return ChronoUnit.DAYS.between(this.borrowDate, end);
    }

    /**
     * 获取剩余天数
     *
     * @return 剩余可借天数（超期返回负数）
     */
    public long getRemainingDays() {
        LocalDateTime end = this.returnDate != null ? this.returnDate : LocalDateTime.now();
        return ChronoUnit.DAYS.between(end, this.dueDate);
    }

    // Getter 和 Setter 方法

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public String getReaderId() {
        return readerId;
    }

    public void setReaderId(String readerId) {
        this.readerId = readerId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDateTime borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }

    public BigDecimal getFine() {
        return fine;
    }

    public void setFine(BigDecimal fine) {
        this.fine = fine;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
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
        return "BorrowRecord{" +
                "recordId=" + recordId +
                ", readerId='" + readerId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", status=" + status +
                ", fine=" + fine +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        BorrowRecord that = (BorrowRecord) o;

        return recordId == that.recordId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(recordId);
    }
}

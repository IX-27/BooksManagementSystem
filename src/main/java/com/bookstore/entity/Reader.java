package com.bookstore.entity;

/**
 * 类：Reader（读者）
 * 继承自Person，代表图书馆的读者
 * 体现了继承特性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class Reader extends Person {

    private static final long serialVersionUID = 1L;

    /**
     * 读者ID（唯一标识）
     */
    private String readerId;

    /**
     * 读者类型枚举
     */
    private ReaderType readerType;

    /**
     * 已借图书数量
     */
    private int borrowedCount;

    /**
     * 最大可借数量
     */
    private int maxBorrowCount;

    /**
     * 枚举：读者类型
     */
    public enum ReaderType {
        /**
         * 本科生
         */
        UNDERGRADUATE("本科生", 5, 30),

        /**
         * 研究生
         */
        GRADUATE("研究生", 10, 60),

        /**
         * 教师
         */
        TEACHER("教师", 20, 90);

        // 类型描述
        private final String description;
        // 最大可借数量
        private final int maxBorrowCount;
        // 借阅期限（天）
        private final int borrowDays;

        ReaderType(String description, int maxBorrowCount, int borrowDays) {
            this.description = description;
            this.maxBorrowCount = maxBorrowCount;
            this.borrowDays = borrowDays;
        }

        public String getDescription() {
            return description;
        }

        public int getMaxBorrowCount() {
            return maxBorrowCount;
        }

        public int getBorrowDays() {
            return borrowDays;
        }
    }

    /**
     * 无参构造方法
     */
    public Reader() {
        super();
    }

    /**
     * 重载构造方法：带ID和姓名
     *
     * @param readerId 读者ID
     * @param name     姓名
     */
    public Reader(String readerId, String name) {
        super(name);
        this.readerId = readerId;
    }

    /**
     * 重载构造方法：带基本信息
     *
     * @param readerId   读者ID
     * @param name       姓名
     * @param readerType 读者类型
     */
    public Reader(String readerId, String name, ReaderType readerType) {
        super(name);
        this.readerId = readerId;
        this.readerType = readerType;
        this.maxBorrowCount = readerType.getMaxBorrowCount();
        this.borrowedCount = 0;
    }

    /**
     * 重载构造方法：带全部参数
     *
     * @param readerId      读者ID
     * @param name          姓名
     * @param readerType    读者类型
     * @param borrowedCount 已借数量
     * @param phone         电话
     * @param email         邮箱
     */
    public Reader(String readerId, String name, ReaderType readerType,
                  int borrowedCount, String phone, String email) {
        super(name, phone, email);
        this.readerId = readerId;
        this.readerType = readerType;
        this.borrowedCount = borrowedCount;
        this.maxBorrowCount = readerType.getMaxBorrowCount();
    }

    /**
     * 实现抽象方法：获取ID
     *
     * @return 读者ID
     */
    @Override
    public String getId() {
        return readerId;
    }

    /**
     * 实现抽象方法：获取类型
     *
     * @return 读者类型
     */
    @Override
    public String getType() {
        return readerType != null ? readerType.getDescription() : "未知";
    }

    /**
     * 覆盖父类方法：获取详细信息
     * 体现了方法覆盖特性
     *
     * @return 读者详细信息
     */
    @Override
    public String getInfo() {
        return String.format("读者ID: %s, %s, 已借: %d/%d",
                readerId,
                super.getInfo(),
                borrowedCount,
                maxBorrowCount);
    }

    /**
     * 借书操作
     * 增加已借数量
     *
     * @return 是否借阅成功
     */
    public boolean borrowBook() {
        if (borrowedCount >= maxBorrowCount) {
            return false;
        }
        borrowedCount++;
        return true;
    }

    /**
     * 还书操作
     * 减少已借数量
     *
     * @return 是否归还成功
     */
    public boolean returnBook() {
        if (borrowedCount <= 0) {
            return false;
        }
        borrowedCount--;
        return true;
    }

    /**
     * 检查是否可以继续借书
     *
     * @return 是否可借
     */
    public boolean canBorrow() {
        return borrowedCount < maxBorrowCount;
    }

    /**
     * 获取借阅期限（天数）
     *
     * @return 借阅天数
     */
    public int getBorrowDays() {
        return readerType != null ? readerType.getBorrowDays() : 30;
    }

    /**
     * 获取剩余可借数量
     *
     * @return 剩余可借数量
     */
    public int getRemainingBorrowCount() {
        return maxBorrowCount - borrowedCount;
    }

    // Getter 和 Setter 方法

    public String getReaderId() {
        return readerId;
    }

    public void setReaderId(String readerId) {
        this.readerId = readerId;
    }

    public ReaderType getReaderType() {
        return readerType;
    }

    public void setReaderType(ReaderType readerType) {
        this.readerType = readerType;
        this.maxBorrowCount = readerType.getMaxBorrowCount();
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void setBorrowedCount(int borrowedCount) {
        this.borrowedCount = borrowedCount;
    }

    public int getMaxBorrowCount() {
        return maxBorrowCount;
    }

    public void setMaxBorrowCount(int maxBorrowCount) {
        this.maxBorrowCount = maxBorrowCount;
    }

    @Override
    public String toString() {
        return "Reader{" +
                "readerId='" + readerId + '\'' +
                ", readerType=" + readerType +
                ", borrowedCount=" + borrowedCount +
                ", maxBorrowCount=" + maxBorrowCount +
                "} " + super.toString();
    }
}

package com.bookstore.entity;

/**
 * 类：UndergraduateReader（本科生读者）
 * 继承自Reader，专门表示本科生类型的读者
 * 体现了继承特性和多态性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class UndergraduateReader extends Reader {

    private static final long serialVersionUID = 1L;

    /**
     * 本科生学号前缀
     */
    public static final String ID_PREFIX = "S";

    /**
     * 默认构造方法
     */
    public UndergraduateReader() {
        super();
        super.setReaderType(ReaderType.UNDERGRADUATE);
    }

    /**
     * 重载构造方法
     *
     * @param readerId 学号
     * @param name     姓名
     */
    public UndergraduateReader(String readerId, String name) {
        super(readerId, name, ReaderType.UNDERGRADUATE);
    }

    /**
     * 重载构造方法：带联系方式
     *
     * @param readerId 学号
     * @param name     姓名
     * @param phone    电话
     * @param email    邮箱
     */
    public UndergraduateReader(String readerId, String name, String phone, String email) {
        super(readerId, name, ReaderType.UNDERGRADUATE, 0, phone, email);
    }

    /**
     * 重载构造方法：包含已借数量
     *
     * @param readerId      学号
     * @param name          姓名
     * @param borrowedCount 已借数量
     * @param phone         电话
     * @param email         邮箱
     */
    public UndergraduateReader(String readerId, String name, int borrowedCount,
                               String phone, String email) {
        super(readerId, name, ReaderType.UNDERGRADUATE, borrowedCount, phone, email);
    }

    /**
     * 覆盖父类方法：验证学号格式
     * 本科生的学号以'S'开头
     *
     * @return 学号是否有效
     */
    @Override
    public boolean canBorrow() {
        // 验证学号格式
        if (getReaderId() != null && !getReaderId().startsWith(ID_PREFIX)) {
            return false;
        }
        return super.canBorrow();
    }

    /**
     * 获取本科生特有的借阅规则说明
     *
     * @return 规则说明
     */
    public String getBorrowRule() {
        return String.format("本科生最多可借%d本，借期%d天",
                getMaxBorrowCount(), getBorrowDays());
    }

    @Override
    public String toString() {
        return "UndergraduateReader{" +
                "studentId='" + getReaderId() + '\'' +
                ", name='" + getName() + '\'' +
                ", borrowedCount=" + getBorrowedCount() +
                '}';
    }
}

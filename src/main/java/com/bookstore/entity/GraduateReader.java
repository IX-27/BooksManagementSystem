package com.bookstore.entity;

/**
 * 类：GraduateReader（研究生读者）
 * 继承自Reader，专门表示研究生类型的读者
 * 研究生比本科生有更多的借阅权限
 * 体现了继承和多态特性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class GraduateReader extends Reader {

    private static final long serialVersionUID = 1L;

    /**
     * 研究生学号前缀
     */
    public static final String ID_PREFIX = "G";

    /**
     * 研究生导师姓名
     */
    private String supervisor;

    /**
     * 默认构造方法
     */
    public GraduateReader() {
        super();
        super.setReaderType(ReaderType.GRADUATE);
    }

    /**
     * 重载构造方法
     *
     * @param readerId 学号
     * @param name     姓名
     */
    public GraduateReader(String readerId, String name) {
        super(readerId, name, ReaderType.GRADUATE);
    }

    /**
     * 重载构造方法：带联系方式
     *
     * @param readerId 学号
     * @param name     姓名
     * @param phone    电话
     * @param email    邮箱
     */
    public GraduateReader(String readerId, String name, String phone, String email) {
        super(readerId, name, ReaderType.GRADUATE, 0, phone, email);
    }

    /**
     * 重载构造方法：包含导师信息
     *
     * @param readerId  学号
     * @param name      姓名
     * @param phone     电话
     * @param email     邮箱
     * @param supervisor 导师姓名
     */
    public GraduateReader(String readerId, String name, String phone, String email, String supervisor) {
        super(readerId, name, ReaderType.GRADUATE, 0, phone, email);
        this.supervisor = supervisor;
    }

    /**
     * 重载构造方法：包含已借数量
     *
     * @param readerId      学号
     * @param name          姓名
     * @param borrowedCount 已借数量
     * @param phone         电话
     * @param email         邮箱
     * @param supervisor    导师姓名
     */
    public GraduateReader(String readerId, String name, int borrowedCount,
                          String phone, String email, String supervisor) {
        super(readerId, name, ReaderType.GRADUATE, borrowedCount, phone, email);
        this.supervisor = supervisor;
    }

    /**
     * 覆盖父类方法：验证学号格式
     * 研究生的学号以'G'开头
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
     * 获取研究生特有的借阅规则说明
     * 研究生的借阅权限比本科生高
     *
     * @return 规则说明
     */
    public String getBorrowRule() {
        return String.format("研究生最多可借%d本，借期%d天（比本科生权限更高）",
                getMaxBorrowCount(), getBorrowDays());
    }

    /**
     * 获取导师信息
     *
     * @return 导师姓名
     */
    public String getSupervisor() {
        return supervisor;
    }

    /**
     * 设置导师信息
     *
     * @param supervisor 导师姓名
     */
    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }

    @Override
    public String toString() {
        return "GraduateReader{" +
                "studentId='" + getReaderId() + '\'' +
                ", name='" + getName() + '\'' +
                ", supervisor='" + supervisor + '\'' +
                ", borrowedCount=" + getBorrowedCount() +
                '}';
    }
}

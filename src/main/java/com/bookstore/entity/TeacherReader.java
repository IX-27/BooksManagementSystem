package com.bookstore.entity;

/**
 * 类：TeacherReader（教师读者）
 * 继承自Reader，专门表示教师类型的读者
 * 教师拥有最高的借阅权限
 * 体现了继承和多态特性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class TeacherReader extends Reader {

    private static final long serialVersionUID = 1L;

    /**
     * 教师工号前缀
     */
    public static final String ID_PREFIX = "T";

    /**
     * 所属院系
     */
    private String department;

    /**
     * 职称
     */
    private String title;

    /**
     * 默认构造方法
     */
    public TeacherReader() {
        super();
        super.setReaderType(ReaderType.TEACHER);
    }

    /**
     * 重载构造方法
     *
     * @param readerId 工号
     * @param name     姓名
     */
    public TeacherReader(String readerId, String name) {
        super(readerId, name, ReaderType.TEACHER);
    }

    /**
     * 重载构造方法：带联系方式
     *
     * @param readerId 工号
     * @param name     姓名
     * @param phone    电话
     * @param email    邮箱
     */
    public TeacherReader(String readerId, String name, String phone, String email) {
        super(readerId, name, ReaderType.TEACHER, 0, phone, email);
    }

    /**
     * 重载构造方法：包含职称和院系
     *
     * @param readerId   工号
     * @param name       姓名
     * @param phone      电话
     * @param email      邮箱
     * @param department 院系
     * @param title      职称
     */
    public TeacherReader(String readerId, String name, String phone, String email,
                         String department, String title) {
        super(readerId, name, ReaderType.TEACHER, 0, phone, email);
        this.department = department;
        this.title = title;
    }

    /**
     * 重载构造方法：包含已借数量
     *
     * @param readerId      工号
     * @param name          姓名
     * @param borrowedCount 已借数量
     * @param phone         电话
     * @param email         邮箱
     * @param department    院系
     * @param title         职称
     */
    public TeacherReader(String readerId, String name, int borrowedCount,
                         String phone, String email, String department, String title) {
        super(readerId, name, ReaderType.TEACHER, borrowedCount, phone, email);
        this.department = department;
        this.title = title;
    }

    /**
     * 覆盖父类方法：验证工号格式
     * 教师的工号以'T'开头
     *
     * @return 工号是否有效
     */
    @Override
    public boolean canBorrow() {
        // 验证工号格式
        if (getReaderId() != null && !getReaderId().startsWith(ID_PREFIX)) {
            return false;
        }
        return super.canBorrow();
    }

    /**
     * 获取教师特有的借阅规则说明
     * 教师拥有最高的借阅权限
     *
     * @return 规则说明
     */
    public String getBorrowRule() {
        return String.format("教师最多可借%d本，借期%d天（最高权限）",
                getMaxBorrowCount(), getBorrowDays());
    }

    /**
     * 获取院系
     *
     * @return 院系名称
     */
    public String getDepartment() {
        return department;
    }

    /**
     * 设置院系
     *
     * @param department 院系名称
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * 获取职称
     *
     * @return 职称
     */
    public String getTitle() {
        return title;
    }

    /**
     * 设置职称
     *
     * @param title 职称
     */
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "TeacherReader{" +
                "teacherId='" + getReaderId() + '\'' +
                ", name='" + getName() + '\'' +
                ", title='" + title + '\'' +
                ", department='" + department + '\'' +
                ", borrowedCount=" + getBorrowedCount() +
                '}';
    }
}

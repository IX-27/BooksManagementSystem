package com.bookstore.entity;

import java.io.Serializable;

/**
 * 抽象类：Person（人员）
 * 作为系统中所有人员相关类的基类
 * 体现了抽象特性
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public abstract class Person implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 姓名
     */
    private String name;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * 无参构造方法
     */
    public Person() {
    }

    /**
     * 重载构造方法：带姓名参数
     * 体现了方法重载特性
     *
     * @param name 姓名
     */
    public Person(String name) {
        this.name = name;
    }

    /**
     * 重载构造方法：带全部参数
     *
     * @param name  姓名
     * @param phone 电话
     * @param email 邮箱
     */
    public Person(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    /**
     * 抽象方法：获取人员ID
     * 子类必须实现此方法，体现了抽象特性
     *
     * @return 人员ID
     */
    public abstract String getId();

    /**
     * 抽象方法：获取人员类型
     *
     * @return 人员类型描述
     */
    public abstract String getType();

    /**
     * 获取个人信息
     * 可以被子类覆盖以提供更详细的信息
     *
     * @return 个人信息字符串
     */
    public String getInfo() {
        return String.format("姓名: %s, 电话: %s, 邮箱: %s", name, phone, email);
    }

    // Getter 和 Setter 方法
    // 体现了封装特性，通过公共方法访问私有属性

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Person person = (Person) o;

        return name != null ? name.equals(person.name) : person.name == null;
    }

    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }
}

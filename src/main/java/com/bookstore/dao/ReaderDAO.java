package com.bookstore.dao;

import com.bookstore.entity.Reader;
import com.bookstore.entity.Reader.ReaderType;

import java.util.List;

/**
 * 接口：ReaderDAO（读者数据访问接口）
 * 继承BaseDAO接口，添加读者特有的查询方法
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public interface ReaderDAO extends BaseDAO<Reader, String> {

    /**
     * 根据姓名查询读者
     *
     * @param name 读者姓名（支持模糊查询）
     * @return 读者列表
     */
    List<Reader> findByName(String name);

    /**
     * 根据读者类型查询
     *
     * @param type 读者类型
     * @return 读者列表
     */
    List<Reader> findByType(ReaderType type);

    /**
     * 根据电话查询读者
     *
     * @param phone 电话号码
     * @return 读者对象
     */
    Reader findByPhone(String phone);

    /**
     * 根据邮箱查询读者
     *
     * @param email 电子邮箱
     * @return 读者对象
     */
    Reader findByEmail(String email);

    /**
     * 查询所有有借阅记录的读者
     *
     * @return 读者列表
     */
    List<Reader> findBorrowingReaders();

    /**
     * 查询已达到借阅上限的读者
     *
     * @return 读者列表
     */
    List<Reader> findMaxBorrowedReaders();

    /**
     * 查询有超期未还图书的读者
     *
     * @return 读者列表
     */
    List<Reader> findOverdueReaders();

    /**
     * 更新读者借阅数量
     *
     * @param readerId 读者ID
     * @param delta    变化量（正数增加，负数减少）
     * @return 是否更新成功
     */
    boolean updateBorrowedCount(String readerId, int delta);

    /**
     * 验证读者是否可以借书
     * 检查读者是否存在、是否达到借阅上限等
     *
     * @param readerId 读者ID
     * @return 是否可以借书
     */
    boolean canBorrow(String readerId);
}

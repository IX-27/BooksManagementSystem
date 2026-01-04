package com.bookstore.dao;

import java.util.List;

/**
 * 接口：BaseDAO（基础数据访问接口）
 * 定义了通用的CRUD操作
 * 体现了接口编程原则，使业务逻辑与具体实现解耦
 * 使用泛型支持不同实体类型
 *
 * @param <T> 实体类型
 * @param <K> 主键类型
 * @author 学海图书馆系统
 * @version 1.0
 */
public interface BaseDAO<T, K> {

    /**
     * 插入实体
     *
     * @param entity 要插入的实体
     * @return 是否插入成功
     */
    boolean insert(T entity);

    /**
     * 根据ID删除实体
     *
     * @param id 主键
     * @return 是否删除成功
     */
    boolean deleteById(K id);

    /**
     * 更新实体
     *
     * @param entity 要更新的实体
     * @return 是否更新成功
     */
    boolean update(T entity);

    /**
     * 根据ID查询实体
     *
     * @param id 主键
     * @return 实体对象，不存在返回null
     */
    T findById(K id);

    /**
     * 查询所有实体
     *
     * @return 实体列表
     */
    List<T> findAll();

    /**
     * 查询实体总数
     *
     * @return 总数
     */
    int count();

    /**
     * 检查实体是否存在
     *
     * @param id 主键
     * @return 是否存在
     */
    boolean exists(K id);
}

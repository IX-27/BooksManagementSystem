package com.bookstore.service;

import com.bookstore.dao.ReaderDAO;
import com.bookstore.dao.impl.ReaderDAOImpl;
import com.bookstore.entity.Reader;
import com.bookstore.entity.Reader.ReaderType;

import java.util.List;

/**
 * 类：ReaderService（读者服务类）
 * 提供读者管理的业务逻辑
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class ReaderService {

    private final ReaderDAO readerDAO;

    public ReaderService() {
        this.readerDAO = new ReaderDAOImpl();
    }

    public ReaderService(ReaderDAO readerDAO) {
        this.readerDAO = readerDAO;
    }

    /**
     * 获取所有读者
     */
    public List<Reader> getAllReaders() {
        return readerDAO.findAll();
    }

    /**
     * 根据ID获取读者
     */
    public Reader getReaderById(String readerId) {
        return readerDAO.findById(readerId);
    }

    /**
     * 添加读者
     */
    public boolean addReader(Reader reader) {
        return readerDAO.insert(reader);
    }

    /**
     * 更新读者
     */
    public boolean updateReader(Reader reader) {
        return readerDAO.update(reader);
    }

    /**
     * 删除读者
     */
    public boolean deleteReader(String readerId) {
        return readerDAO.deleteById(readerId);
    }

    /**
     * 根据姓名搜索读者
     */
    public List<Reader> searchByName(String name) {
        return readerDAO.findByName(name);
    }

    /**
     * 根据类型搜索读者
     */
    public List<Reader> searchByType(ReaderType type) {
        return readerDAO.findByType(type);
    }

    /**
     * 检查读者是否存在
     */
    public boolean readerExists(String readerId) {
        return readerDAO.exists(readerId);
    }

    /**
     * 检查读者是否可以借书
     */
    public boolean canBorrow(String readerId) {
        return readerDAO.canBorrow(readerId);
    }

    /**
     * 获取读者总数
     */
    public int getReaderCount() {
        return readerDAO.count();
    }

    /**
     * 根据ID和类型创建具体读者对象
     * 体现多态特性
     */
    public Reader createReader(String readerId, String name, ReaderType type,
                               String phone, String email) {
        Reader reader;

        switch (type) {
            case UNDERGRADUATE:
                reader = new com.bookstore.entity.UndergraduateReader(readerId, name, phone, email);
                break;
            case GRADUATE:
                reader = new com.bookstore.entity.GraduateReader(readerId, name, phone, email);
                break;
            case TEACHER:
                reader = new com.bookstore.entity.TeacherReader(readerId, name, phone, email);
                break;
            default:
                reader = new Reader(readerId, name, type);
        }

        reader.setPhone(phone);
        reader.setEmail(email);

        return reader;
    }
}

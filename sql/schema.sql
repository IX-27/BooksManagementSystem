-- ====================================================
-- 学海图书馆管理系统 - 数据库初始化脚本
-- Database: MySQL
-- ====================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE library_db;

-- ====================================================
-- 1. 读者表 (readers)
-- ====================================================
CREATE TABLE IF NOT EXISTS readers (
    reader_id VARCHAR(20) PRIMARY KEY COMMENT '读者ID（唯一标识）',
    reader_name VARCHAR(50) NOT NULL COMMENT '读者姓名',
    reader_type ENUM('UNDERGRADUATE', 'GRADUATE', 'TEACHER') NOT NULL COMMENT '读者类型：本科生、研究生、教师',
    borrowed_count INT DEFAULT 0 COMMENT '已借图书数量',
    max_borrow_count INT NOT NULL COMMENT '最大可借数量',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '电话',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CHECK (borrowed_count >= 0),
    CHECK (borrowed_count <= max_borrow_count)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='读者表';

-- ====================================================
-- 2. 图书表 (books)
-- ====================================================
CREATE TABLE IF NOT EXISTS books (
    isbn VARCHAR(20) PRIMARY KEY COMMENT 'ISBN（唯一标识）',
    book_title VARCHAR(200) NOT NULL COMMENT '书名',
    author VARCHAR(100) NOT NULL COMMENT '作者',
    publisher VARCHAR(100) COMMENT '出版社',
    price DECIMAL(10,2) CHECK (price >= 0) COMMENT '价格',
    total_quantity INT NOT NULL DEFAULT 1 COMMENT '总数量',
    available_quantity INT NOT NULL DEFAULT 1 COMMENT '可借数量',
    is_borrowable BOOLEAN DEFAULT TRUE COMMENT '是否可借',
    category VARCHAR(50) COMMENT '图书分类',
    description TEXT COMMENT '图书描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CHECK (total_quantity >= 0),
    CHECK (available_quantity >= 0),
    CHECK (available_quantity <= total_quantity)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书表';

-- ====================================================
-- 3. 借阅记录表 (borrow_records)
-- ====================================================
CREATE TABLE IF NOT EXISTS borrow_records (
    record_id INT AUTO_INCREMENT PRIMARY KEY COMMENT '记录ID',
    reader_id VARCHAR(20) NOT NULL COMMENT '读者ID',
    isbn VARCHAR(20) NOT NULL COMMENT '图书ISBN',
    borrow_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '借出日期',
    due_date DATETIME NOT NULL COMMENT '应还日期',
    return_date DATETIME COMMENT '实际归还日期',
    record_status ENUM('BORROWED', 'RETURNED', 'OVERDUE') NOT NULL DEFAULT 'BORROWED' COMMENT '状态：在借、已还、超期',
    fine DECIMAL(10,2) DEFAULT 0.00 COMMENT '罚金',
    remark VARCHAR(200) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (reader_id) REFERENCES readers(reader_id) ON DELETE CASCADE,
    FOREIGN KEY (isbn) REFERENCES books(isbn) ON DELETE CASCADE,
    INDEX idx_reader_id (reader_id),
    INDEX idx_isbn (isbn),
    INDEX idx_status (record_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='借阅记录表';

-- ====================================================
-- 4. 初始化测试数据
-- ====================================================

-- 插入测试读者数据
INSERT INTO readers (reader_id, reader_name, reader_type, borrowed_count, max_borrow_count, email, phone) VALUES
('S2023001', '张三', 'UNDERGRADUATE', 0, 5, 'zhangsan@school.edu', '13800138001'),
('S2023002', '李四', 'UNDERGRADUATE', 0, 5, 'lisi@school.edu', '13800138002'),
('G2023001', '王五', 'GRADUATE', 0, 10, 'wangwu@school.edu', '13800138003'),
('T2023001', '赵教授', 'TEACHER', 0, 20, 'zhao@school.edu', '13800138004');

-- 插入测试图书数据
INSERT INTO books (isbn, book_title, author, publisher, price, total_quantity, available_quantity, is_borrowable, category, description) VALUES
('9787111544937', 'Java核心技术 卷I', 'Cay S. Horstmann', '机械工业出版社', 99.00, 5, 5, TRUE, '编程', 'Java经典教程'),
('9787111213826', 'Effective Java', 'Joshua Bloch', '机械工业出版社', 89.00, 3, 3, TRUE, '编程', 'Java最佳实践'),
('9787121302923', '深入理解Java虚拟机', '周志明', '电子工业出版社', 79.00, 4, 4, TRUE, '编程', 'JVM深入解析'),
('9787115428028', '算法导论', 'Thomas H. Cormen', '机械工业出版社', 128.00, 2, 2, TRUE, '算法', '算法经典教材'),
('9787302315646', '数据结构与算法分析', 'Mark Allen Weiss', '清华大学出版社', 69.00, 6, 6, TRUE, '算法', '数据结构教程');

-- ====================================================
-- 5. 创建常用查询视图
-- ====================================================

-- 当前借阅视图（显示所有在借和超期的记录）
CREATE OR VIEW v_current_borrows AS
SELECT
    br.record_id,
    br.reader_id,
    r.reader_name,
    r.reader_type,
    br.isbn,
    b.book_title,
    b.author,
    br.borrow_date,
    br.due_date,
    br.record_status,
    CASE
        WHEN br.record_status = 'OVERDUE' THEN DATEDIFF(NOW(), br.due_date)
        ELSE 0
    END AS overdue_days
FROM borrow_records br
JOIN readers r ON br.reader_id = r.reader_id
JOIN books b ON br.isbn = b.isbn
WHERE br.record_status IN ('BORROWED', 'OVERDUE');

-- 图书库存视图
CREATE OR VIEW v_book_inventory AS
SELECT
    isbn,
    book_title,
    author,
    publisher,
    total_quantity,
    available_quantity,
    (total_quantity - available_quantity) AS borrowed_quantity,
    CASE
        WHEN available_quantity = 0 THEN '不可借'
        WHEN available_quantity > 0 THEN '可借'
    END AS status
FROM books;

-- ====================================================
-- 6. 创建存储过程
-- ====================================================

DELIMITER //

-- 借书存储过程
CREATE PROCEDURE sp_borrow_book(
    IN p_reader_id VARCHAR(20),
    IN p_isbn VARCHAR(20),
    OUT p_result INT,
    OUT p_message VARCHAR(200)
)
BEGIN
    DECLARE v_borrowed_count INT;
    DECLARE v_max_borrow_count INT;
    DECLARE v_available_quantity INT;
    DECLARE v_borrow_days INT;

    -- 检查读者是否存在
    SELECT borrowed_count, max_borrow_count INTO v_borrowed_count, v_max_borrow_count
    FROM readers WHERE reader_id = p_reader_id;

    IF NOT FOUND THEN
        SET p_result = -1;
        SET p_message = '读者不存在';
        LEAVE sp_borrow_book;
    END IF;

    -- 检查图书是否存在且可借
    SELECT available_quantity INTO v_available_quantity
    FROM books WHERE isbn = p_isbn;

    IF NOT FOUND THEN
        SET p_result = -2;
        SET p_message = '图书不存在';
        LEAVE sp_borrow_book;
    END IF;

    IF v_available_quantity <= 0 THEN
        SET p_result = -3;
        SET p_message = '图书库存不足';
        LEAVE sp_borrow_book;
    END IF;

    -- 检查读者是否超过借阅上限
    IF v_borrowed_count >= v_max_borrow_count THEN
        SET p_result = -4;
        SET p_message = '已达到最大借阅数量';
        LEAVE sp_borrow_book;
    END IF;

    -- 获取读者类型对应的借阅天数
    SELECT
        CASE reader_type
            WHEN 'UNDERGRADUATE' THEN 30
            WHEN 'GRADUATE' THEN 60
            WHEN 'TEACHER' THEN 90
        END INTO v_borrow_days
    FROM readers WHERE reader_id = p_reader_id;

    -- 创建借阅记录
    INSERT INTO borrow_records (reader_id, isbn, borrow_date, due_date, record_status)
    VALUES (p_reader_id, p_isbn, NOW(), DATE_ADD(NOW(), INTERVAL v_borrow_days DAY), 'BORROWED');

    -- 更新读者已借数量
    UPDATE readers SET borrowed_count = borrowed_count + 1 WHERE reader_id = p_reader_id;

    -- 更新图书可借数量
    UPDATE books SET available_quantity = available_quantity - 1 WHERE isbn = p_isbn;

    SET p_result = 0;
    SET p_message = '借书成功';
END //

-- 还书存储过程
CREATE PROCEDURE sp_return_book(
    IN p_record_id INT,
    OUT p_result INT,
    OUT p_message VARCHAR(200)
)
BEGIN
    DECLARE v_reader_id VARCHAR(20);
    DECLARE v_isbn VARCHAR(20);
    DECLARE v_due_date DATETIME;
    DECLARE v_record_status VARCHAR(20);

    -- 获取借阅记录信息
    SELECT reader_id, isbn, due_date, record_status
    INTO v_reader_id, v_isbn, v_due_date, v_record_status
    FROM borrow_records
    WHERE record_id = p_record_id;

    IF NOT FOUND THEN
        SET p_result = -1;
        SET p_message = '借阅记录不存在';
        LEAVE sp_return_book;
    END IF;

    IF v_record_status = 'RETURNED' THEN
        SET p_result = -2;
        SET p_message = '该图书已归还';
        LEAVE sp_return_book;
    END IF;

    -- 更新借阅记录
    UPDATE borrow_records
    SET return_date = NOW(),
        record_status = 'RETURNED',
        fine = CASE
            WHEN NOW() > v_due_date THEN DATEDIFF(NOW(), v_due_date) * 0.5
            ELSE 0
        END
    WHERE record_id = p_record_id;

    -- 更新读者已借数量
    UPDATE readers SET borrowed_count = borrowed_count - 1 WHERE reader_id = v_reader_id;

    -- 更新图书可借数量
    UPDATE books SET available_quantity = available_quantity + 1 WHERE isbn = v_isbn;

    SET p_result = 0;
    SET p_message = '还书成功';
END //

DELIMITER ;

-- ====================================================
-- 7. 创建触发器（自动更新超期状态）
-- ====================================================

DELIMITER //

CREATE TRIGGER trg_check_overdue
BEFORE INSERT ON borrow_records
FOR EACH ROW
BEGIN
    -- 这里可以添加自动检查超期的逻辑
    -- 实际超期更新通常由定时任务处理
END //

DELIMITER ;

-- ====================================================
-- 完成初始化
-- ====================================================
SELECT '数据库初始化完成！' AS message;
SELECT COUNT(*) AS reader_count FROM readers;
SELECT COUNT(*) AS book_count FROM books;

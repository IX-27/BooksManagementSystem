# 学海图书借阅管理系统 - 项目总结

## 项目概况

本项目是一个完整的Java Web图书借阅管理系统，面向对象程序设计课程设计作品。系统充分体现了面向对象编程的核心特性，实现了图书、读者和借阅流程的信息化管理。

## 技术栈

| 技术类别 | 技术选型 |
|---------|---------|
| 编程语言 | Java 8+ |
| Web框架 | Servlet + JSP |
| 数据库 | MySQL 5.7+ |
| 数据访问 | JDBC |
| 构建工具 | Maven (可选) |
| Web容器 | Tomcat 9.0+ |

## 项目结构

```
book-store/
├── src/main/
│   ├── java/com/bookstore/
│   │   ├── entity/          # 7个实体类
│   │   │   ├── Person.java              (抽象类)
│   │   │   ├── Reader.java
│   │   │   ├── UndergraduateReader.java (子类)
│   │   │   ├── GraduateReader.java      (子类)
│   │   │   ├── TeacherReader.java       (子类)
│   │   │   ├── Book.java
│   │   │   └── BorrowRecord.java
│   │   ├── dao/             # 数据访问接口
│   │   │   ├── BaseDAO.java
│   │   │   ├── BookDAO.java
│   │   │   ├── ReaderDAO.java
│   │   │   └── BorrowRecordDAO.java
│   │   ├── dao/impl/        # DAO实现类
│   │   │   ├── BookDAOImpl.java
│   │   │   ├── ReaderDAOImpl.java
│   │   │   └── BorrowRecordDAOImpl.java
│   │   ├── service/         # 业务逻辑层
│   │   │   ├── BookService.java
│   │   │   ├── ReaderService.java
│   │   │   └── BorrowService.java
│   │   ├── servlet/         # Web控制器
│   │   │   ├── BookServlet.java
│   │   │   └── BorrowServlet.java
│   │   └── util/            # 工具类
│   │       └── DBUtil.java
│   ├── webapp/
│   │   ├── WEB-INF/web.xml
│   │   ├── css/style.css
│   │   └── index.jsp
│   └── resources/
│       └── db.properties
├── sql/
│   └── schema.sql          # 数据库初始化脚本
├── docs/                   # 项目文档
│   ├── OOP_DESIGN.md      # 面向对象设计文档
│   └── DEPLOYMENT.md      # 部署指南
├── pom.xml                # Maven配置
├── README.md              # 项目说明
└── .gitignore
```

## 核心功能实现

### 1. 图书管理

**功能清单**：
- ✅ 添加图书
- ✅ 查询图书列表
- ✅ 按条件搜索（书名、作者、分类）
- ✅ 修改图书信息
- ✅ 删除图书
- ✅ 库存管理

**实现文件**：
- `Book.java` - 图书实体类
- `BookDAO.java` - 数据访问接口
- `BookDAOImpl.java` - 数据访问实现
- `BookService.java` - 业务逻辑
- `BookServlet.java` - Web控制器

### 2. 读者管理

**功能清单**：
- ✅ 添加读者
- ✅ 查询读者列表
- ✅ 按类型查询
- ✅ 修改读者信息
- ✅ 删除读者
- ✅ 借阅权限管理

**实现文件**：
- `Person.java` - 抽象父类
- `Reader.java` - 读者基类
- `UndergraduateReader.java` - 本科生
- `GraduateReader.java` - 研究生
- `TeacherReader.java` - 教师
- `ReaderDAO.java` - 数据访问接口
- `ReaderDAOImpl.java` - 数据访问实现
- `ReaderService.java` - 业务逻辑

### 3. 借还管理

**功能清单**：
- ✅ 借书操作
- ✅ 还书操作
- ✅ 续借功能
- ✅ 超期罚金计算
- ✅ 借阅记录查询
- ✅ 超期记录管理

**实现文件**：
- `BorrowRecord.java` - 借阅记录实体
- `BorrowRecordDAO.java` - 数据访问接口
- `BorrowRecordDAOImpl.java` - 数据访问实现
- `BorrowService.java` - 业务逻辑
- `BorrowServlet.java` - Web控制器

## 面向对象特性体现

### 1. 继承

```
Person (抽象类)
  └── Reader
      ├── UndergraduateReader
      ├── GraduateReader
      └── TeacherReader
```

**体现**：
- 子类继承父类的属性和方法
- 避免代码重复
- 建立清晰的类层次

### 2. 多态

**方法覆盖**：
```java
// Reader类
public boolean canBorrow() { ... }

// UndergraduateReader覆盖
@Override
public boolean canBorrow() {
    // 学号验证 + 调用父类方法
}
```

**运行时多态**：
```java
Reader reader = new GraduateReader(...);
reader.getBorrowRule(); // 调用研究生特有实现
```

### 3. 抽象

**抽象类**：
- `Person`类定义了抽象方法`getId()`和`getType()`
- 强制子类实现这些方法

**抽象方法**：
```java
public abstract String getId();
public abstract String getType();
```

### 4. 接口

**接口定义**：
```java
public interface BaseDAO<T, K> {
    boolean insert(T entity);
    boolean deleteById(K id);
    // ...
}
```

**接口实现**：
```java
public class BookDAOImpl implements BookDAO {
    // 实现所有接口方法
}
```

### 5. 封装

**数据封装**：
```java
public class Book {
    private String isbn;      // 私有属性
    private int availableQuantity;

    public String getIsbn() { // 公共访问方法
        return isbn;
    }
}
```

**业务封装**：
- Service层封装业务逻辑
- DAO层封装数据访问
- Servlet层封装请求处理

### 6. 重载

**构造方法重载**：
```java
public Book() { }
public Book(String isbn, String title, String author) { }
public Book(String isbn, String title, ..., String category) { }
```

**方法重载**：
```java
public String returnBook(int recordId) { }
public String returnBook(String readerId, String isbn) { }
```

## 设计原则应用

| 原则 | 应用说明 |
|-----|---------|
| 单一职责 | Entity只负责数据，DAO负责数据访问，Service负责业务逻辑 |
| 开闭原则 | 添加新读者类型只需创建新子类，无需修改现有代码 |
| 里氏替换 | 子类可以替换父类使用，如`Reader r = new GraduateReader()` |
| 依赖倒置 | 依赖接口而非实现，如`private BookDAO bookDAO;` |
| 接口隔离 | BaseDAO定义基础操作，具体DAO扩展特有方法 |

## 数据库设计

### 表结构

1. **readers** - 读者表
   - reader_id (主键)
   - reader_name
   - reader_type
   - borrowed_count
   - max_borrow_count

2. **books** - 图书表
   - isbn (主键)
   - book_title
   - author
   - publisher
   - price
   - total_quantity
   - available_quantity

3. **borrow_records** - 借阅记录表
   - record_id (主键，自增)
   - reader_id (外键)
   - isbn (外键)
   - borrow_date
   - due_date
   - return_date
   - record_status

### 存储过程

- `sp_borrow_book` - 借书存储过程
- `sp_return_book` - 还书存储过程

## 代码统计

| 类别 | 数量 |
|-----|-----|
| 实体类 | 7个 |
| DAO接口 | 4个 |
| DAO实现 | 3个 |
| Service类 | 3个 |
| Servlet类 | 2个 |
| 工具类 | 1个 |
| JSP页面 | 1个（示例） |
| SQL脚本 | 1个 |
| 配置文件 | 3个 |
| 文档 | 4个 |

**代码行数估算**：
- Java代码：约2500行
- SQL代码：约300行
- JSP代码：约100行
- CSS代码：约400行
- 文档：约1500行

**总计**：约4800行

## 项目亮点

1. **完整的面向对象实现**
   - 充分体现OOP核心特性
   - 清晰的类层次结构
   - 合理的接口设计

2. **良好的代码规范**
   - 统一的命名规范
   - 详细的注释文档
   - 清晰的包结构

3. **完善的异常处理**
   - 数据库异常处理
   - 业务逻辑验证
   - 用户友好的提示

4. **安全的实现**
   - 使用PreparedStatement防SQL注入
   - 合理的权限控制
   - 数据验证

5. **可扩展性强**
   - 基于接口编程
   - 使用抽象类
   - 遵循开闭原则

## 未来改进方向

1. **功能扩展**
   - 添加图书预约功能
   - 实现图书评价系统
   - 添加消息通知功能

2. **技术升级**
   - 使用Spring Boot框架
   - 添加Redis缓存
   - 实现RESTful API

3. **性能优化**
   - 使用数据库连接池
   - 添加查询缓存
   - 优化SQL语句

4. **用户体验**
   - 完善前端界面
   - 添加AJAX交互
   - 移动端适配

## 学习价值

本项目作为面向对象程序设计的课程设计，具有以下学习价值：

1. **深入理解OOP**
   - 通过实践理解抽象、继承、多态等概念
   - 学会运用面向对象原则设计系统

2. **掌握Java Web开发**
   - 学习Servlet/JSP技术
   - 理解MVC架构模式
   - 掌握JDBC数据库访问

3. **提升工程能力**
   - 学习项目结构设计
   - 掌握代码规范
   - 培养文档编写能力

4. **培养设计思维**
   - 学会系统设计
   - 理解设计模式
   - 提升架构能力

## 总结

学海图书借阅管理系统是一个完整的、规范的、可运行的Java Web项目。项目充分体现了面向对象编程的思想和特性，代码质量高，结构清晰，功能完善。通过本项目的开发，能够深入理解和掌握面向对象程序设计的核心概念，提升Java Web开发能力，培养良好的编程习惯和工程思维。

---

**项目信息**
- 版本：1.0
- 开发时间：2024年
- 项目类型：课程设计
- 技术领域：Java Web / 面向对象编程

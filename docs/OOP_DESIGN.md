# 面向对象设计文档

## 概述

本文档详细说明了学海图书借阅管理系统中面向对象特性的应用。

## 1. 封装（Encapsulation）

### 1.1 数据封装

所有实体类都实现了良好的数据封装：

```java
public class Book {
    // 私有属性
    private String isbn;
    private String title;
    private int availableQuantity;

    // 公共的getter和setter方法
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
```

### 1.2 业务逻辑封装

业务逻辑封装在Service层：

```java
public class BorrowService {
    // 借书业务逻辑封装
    public String borrowBook(String readerId, String isbn) {
        // 业务逻辑...
    }
}
```

## 2. 继承（Inheritance）

### 2.1 类层次结构

```
Person (抽象类)
  ├── 通用属性和方法
  └── Reader (子类)
      ├── 读者特有属性
      └── Reader的子类们
          ├── UndergraduateReader
          ├── GraduateReader
          └── TeacherReader
```

### 2.2 代码复用

子类继承父类的属性和方法，避免代码重复：

```java
public abstract class Person {
    private String name;
    private String phone;
    private String email;

    // getter和setter方法
    // toString()方法
}

public class Reader extends Person {
    // 继承name, phone, email
    // 添加读者特有属性
    private String readerId;
    private ReaderType readerType;
}
```

## 3. 多态（Polymorphism）

### 3.1 方法覆盖（Override）

不同子类对同一方法有不同实现：

```java
// Reader类中
public boolean canBorrow() {
    return borrowedCount < maxBorrowCount;
}

// UndergraduateReader中覆盖
@Override
public boolean canBorrow() {
    // 额外验证学号格式
    if (getReaderId() != null && !getReaderId().startsWith(ID_PREFIX)) {
        return false;
    }
    return super.canBorrow();
}
```

### 3.2 运行时多态

使用父类类型引用子类对象：

```java
// 父类类型引用
Person person = new UndergraduateReader("S2023001", "张三");
person.getInfo(); // 调用子类实现的方法

// 读者类型引用
Reader reader = new GraduateReader("G2023001", "李四");
reader.getBorrowRule(); // 返回研究生的借阅规则
```

### 3.3 多态参数

方法参数使用父类类型，接受任意子类对象：

```java
public void processReader(Reader reader) {
    // 可以处理任意类型的读者
    reader.canBorrow();
    reader.getBorrowRule();
}

// 调用时传入不同子类
processReader(new UndergraduateReader(...));
processReader(new GraduateReader(...));
processReader(new TeacherReader(...));
```

## 4. 抽象（Abstraction）

### 4.1 抽象类

`Person`类是抽象类，不能实例化：

```java
public abstract class Person implements Serializable {
    private String name;

    // 抽象方法：子类必须实现
    public abstract String getId();
    public abstract String getType();

    // 具体方法：子类可以直接使用或覆盖
    public String getInfo() {
        return String.format("姓名: %s, 电话: %s", name, phone);
    }
}
```

### 4.2 抽象方法

抽象方法定义了规范，强制子类实现：

```java
// Person中的抽象方法
public abstract String getId();

// Reader中的实现
@Override
public String getId() {
    return readerId;
}
```

## 5. 接口（Interface）

### 5.1 接口定义

定义数据访问的规范：

```java
public interface BaseDAO<T, K> {
    boolean insert(T entity);
    boolean deleteById(K id);
    boolean update(T entity);
    T findById(K id);
    List<T> findAll();
}
```

### 5.2 接口继承和扩展

```java
// 继承基础接口，添加特有方法
public interface BookDAO extends BaseDAO<Book, String> {
    List<Book> findByTitle(String title);
    List<Book> findByAuthor(String author);
    boolean borrowBook(String isbn);
    boolean returnBook(String isbn);
}
```

### 5.3 接口实现

```java
public class BookDAOImpl implements BookDAO {
    @Override
    public boolean insert(Book book) {
        // 实现细节
    }

    @Override
    public List<Book> findByTitle(String title) {
        // 实现细节
    }
}
```

## 6. 方法重载（Overloading）

### 6.1 构造方法重载

```java
public class Book {
    // 无参构造
    public Book() {}

    // 部分参数构造
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    // 完整参数构造
    public Book(String isbn, String title, String author, String publisher,
                BigDecimal price, int totalQuantity, int availableQuantity, String category) {
        // 完整初始化
    }
}
```

### 6.2 成员方法重载

```java
public class BorrowService {
    // 通过记录ID还书
    public String returnBook(int recordId) { ... }

    // 通过读者ID和图书ISBN还书
    public String returnBook(String readerId, String isbn) { ... }
}
```

## 7. 设计原则体现

### 7.1 单一职责原则（SRP）

- Entity类：只负责数据表示
- DAO类：只负责数据访问
- Service类：只负责业务逻辑
- Servlet类：只负责请求处理

### 7.2 开闭原则（OCP）

对扩展开放，对修改关闭：

```java
// 添加新的读者类型，只需创建新子类
public class PhDStudentReader extends Reader {
    // 不需要修改现有代码
}
```

### 7.3 里氏替换原则（LSP）

子类可以替换父类使用：

```java
List<Reader> readers = new ArrayList<>();
readers.add(new UndergraduateReader(...));
readers.add(new GraduateReader(...));
readers.add(new TeacherReader(...));

for (Reader reader : readers) {
    reader.canBorrow(); // 多态调用
}
```

### 7.4 依赖倒置原则（DIP）

依赖抽象而不是具体实现：

```java
public class BorrowService {
    // 依赖接口而不是具体实现类
    private final BookDAO bookDAO;
    private final ReaderDAO readerDAO;

    // 通过构造方法注入，便于测试和扩展
    public BorrowService(BookDAO bookDAO, ReaderDAO readerDAO) {
        this.bookDAO = bookDAO;
        this.readerDAO = readerDAO;
    }
}
```

### 7.5 接口隔离原则（ISP）

接口设计精简，客户端不依赖不需要的方法：

```java
// 基础接口：定义最基本的CRUD
public interface BaseDAO<T, K> {
    boolean insert(T entity);
    boolean deleteById(K id);
    // ...
}

// 扩展接口：添加特定领域的方法
public interface BookDAO extends BaseDAO<Book, String> {
    List<Book> findByTitle(String title);
    boolean borrowBook(String isbn);
}
```

## 8. 设计模式应用

### 8.1 工厂模式

根据类型创建具体对象：

```java
public Reader createReader(String readerId, String name, ReaderType type, ...) {
    switch (type) {
        case UNDERGRADUATE:
            return new UndergraduateReader(readerId, name, ...);
        case GRADUATE:
            return new GraduateReader(readerId, name, ...);
        case TEACHER:
            return new TeacherReader(readerId, name, ...);
        default:
            return new Reader(readerId, name, type);
    }
}
```

### 8.2 DAO模式

数据访问对象模式，分离业务逻辑和数据访问：

```
Service层 (业务逻辑)
    ↓
DAO接口 (规范)
    ↓
DAOImpl (实现)
    ↓
数据库
```

### 8.3 单例模式

数据库连接池的管理（工具类）：

```java
public class DBUtil {
    // 私有构造方法
    private DBUtil() {}

    // 静态方法获取连接
    public static Connection getConnection() { ... }
}
```

## 9. 面向对象的优势

### 9.1 代码复用

通过继承减少重复代码，提高开发效率。

### 9.2 易于维护

清晰的类层次和职责划分，便于后期维护和扩展。

### 9.3 灵活性

多态和接口使系统更加灵活，易于添加新功能。

### 9.4 可测试性

依赖接口和抽象类，便于单元测试和Mock。

### 9.5 可扩展性

添加新的读者类型、新的业务规则不需要修改现有代码。

## 10. 总结

本系统充分运用了面向对象编程的核心特性和原则，构建了一个结构清晰、易于维护、可扩展性强的图书管理系统。通过抽象、封装、继承、多态等特性，以及合理的设计模式应用，展示了面向对象设计的优势。

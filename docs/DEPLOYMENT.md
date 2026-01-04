# 部署指南

## 环境要求

### 软件要求

- **JDK**: 1.8 或更高版本
- **MySQL**: 5.7 或更高版本
- **Tomcat**: 9.0 或更高版本
- **Maven**: 3.6+ (如果使用Maven构建)

### 硬件要求

- CPU: 双核及以上
- 内存: 2GB及以上
- 硬盘: 至少1GB可用空间

## 部署步骤

### 方式一：使用Maven部署（推荐）

#### 1. 克隆项目

```bash
git clone <repository-url>
cd book-store
```

#### 2. 配置数据库

```bash
# 登录MySQL
mysql -u root -p

# 执行初始化脚本
source sql/schema.sql
```

#### 3. 修改数据库配置

编辑 `src/main/resources/db.properties`:

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
db.username=root
db.password=your_password
```

#### 4. 构建项目

```bash
# 清理并编译
mvn clean compile

# 打包为WAR文件
mvn clean package
```

#### 5. 部署到Tomcat

将生成的 `target/library-system.war` 复制到Tomcat的webapps目录：

```bash
cp target/library-system.war $TOMCAT_HOME/webapps/
```

#### 6. 启动Tomcat

```bash
cd $TOMCAT_HOME/bin
./startup.sh  # Linux/Mac
startup.bat   # Windows
```

#### 7. 访问系统

打开浏览器访问：`http://localhost:8080/library-system/`

### 方式二：使用IDE部署

#### IntelliJ IDEA

1. **导入项目**
   - File → Open → 选择项目目录

2. **配置数据库**
   - 编辑 `src/main/resources/db.properties`

3. **配置Tomcat**
   - Run → Edit Configurations
   - 添加 Tomcat Server → Local
   - 设置 Deployment 为 WAR exploded

4. **运行项目**
   - 点击 Run 按钮

#### Eclipse

1. **导入项目**
   - File → Import → Maven → Existing Maven Projects
   - 选择项目目录

2. **配置数据库**
   - 编辑 `src/main/resources/db.properties`

3. **配置Tomcat**
   - Window → Preferences → Server → Runtime Environments
   - 添加 Tomcat

4. **运行项目**
   - 右键项目 → Run As → Run on Server

### 方式三：手动部署

#### 1. 准备Tomcat

下载并解压Tomcat到指定目录。

#### 2. 准备MySQL驱动

下载 MySQL Connector J JAR文件，放到以下位置之一：
- `lib/` 目录（项目根目录）
- `$TOMCAT_HOME/lib/`

#### 3. 编译项目

如果不使用Maven，需要手动编译：

```bash
# 创建编译输出目录
mkdir -p build/WEB-INF/classes
mkdir -p build/WEB-INF/lib

# 编译Java源文件
javac -d build/WEB-INF/classes \
     -cp "lib/*;$TOMCAT_HOME/lib/*" \
     src/main/java/com/bookstore/**/*.java

# 复制资源文件
cp -r src/main/webapp/* build/
cp src/main/resources/* build/WEB-INF/classes/
```

#### 4. 打包WAR

```bash
cd build
jar -cvf library-system.war *
```

#### 5. 部署

将 `library-system.war` 复制到 `$TOMCAT_HOME/webapps/`

## 配置说明

### 数据库配置

#### 修改端口号

如果MySQL使用非标准端口（3306），修改URL：

```properties
db.url=jdbc:mysql://localhost:3307/library_db?useSSL=false&serverTimezone=UTC
```

#### 字符编码配置

确保数据库和表使用UTF-8编码：

```sql
CREATE DATABASE library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Tomcat配置

#### 修改端口

编辑 `$TOMCAT_HOME/conf/server.xml`:

```xml
<Connector port="8080" protocol="HTTP/1.1"
           connectionTimeout="20000"
           redirectPort="8443" />
```

#### 内存配置

编辑 `$TOMCAT_HOME/bin/setenv.sh` (Linux) 或 `setenv.bat` (Windows):

```bash
export JAVA_OPTS="-Xms512m -Xmx1024m"
```

## 测试部署

### 1. 检查数据库连接

访问：`http://localhost:8080/library-system/`

如果能正常显示首页，说明数据库连接成功。

### 2. 测试图书管理

进入"图书管理"页面，测试：
- 查询图书列表
- 添加新图书
- 修改图书信息
- 删除图书

### 3. 测试借还功能

进入"借还管理"页面，测试：
- 借书操作
- 还书操作
- 查看借阅记录

## 常见问题

### 1. 数据库连接失败

**问题**：`java.sql.SQLException: Access denied for user`

**解决**：
- 检查 `db.properties` 中的用户名和密码
- 确认MySQL服务已启动
- 验证用户权限

### 2. 页面显示乱码

**问题**：中文字符显示为乱码

**解决**：
- 确保数据库使用UTF-8编码
- 检查 `web.xml` 中的字符过滤器配置
- 确认JSP页面使用UTF-8编码

### 3. 找不到驱动类

**问题**：`java.lang.ClassNotFoundException: com.mysql.cj.jdbc.Driver`

**解决**：
- 将MySQL Connector J JAR添加到 `lib/` 或 `$TOMCAT_HOME/lib/`
- 如果使用Maven，执行 `mvn clean install`

### 4. 端口被占用

**问题**：Tomcat启动失败，端口8080已被占用

**解决**：
- 修改 `server.xml` 中的端口号
- 或停止占用8080端口的其他程序

### 5. 内存不足

**问题**：`java.lang.OutOfMemoryError: Java heap space`

**解决**：
- 增加JVM内存配置
- 修改 `setenv.sh` 或 `setenv.bat`

## 生产环境部署建议

### 1. 安全性

- 修改默认数据库密码
- 使用数据库连接池
- 配置HTTPS
- 启用防火墙

### 2. 性能优化

- 使用连接池（如Druid）
- 配置数据库索引
- 启用GZIP压缩
- 静态资源CDN

### 3. 监控

- 配置日志记录
- 监控系统资源
- 定期备份数据库

### 4. 备份

```bash
# 数据库备份
mysqldump -u root -p library_db > backup_$(date +%Y%m%d).sql

# 恢复
mysql -u root -p library_db < backup_20240101.sql
```

## 维护

### 日志查看

```bash
# Tomcat日志
tail -f $TOMCAT_HOME/logs/catalina.out

# 应用日志
tail -f $TOMCAT_HOME/logs/localhost.*.log
```

### 更新部署

```bash
# 停止Tomcat
$TOMCAT_HOME/bin/shutdown.sh

# 备份旧版本
cp $TOMCAT_HOME/webapps/library-system.war /backup/

# 部署新版本
cp target/library-system.war $TOMCAT_HOME/webapps/

# 启动Tomcat
$TOMCAT_HOME/bin/startup.sh
```

## 联系支持

如遇到部署问题，请联系：
- 技术支持：support@example.com
- 项目维护者：developer@example.com

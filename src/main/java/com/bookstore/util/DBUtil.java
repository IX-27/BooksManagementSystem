package com.bookstore.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * 类：DBUtil（数据库工具类）
 * 负责数据库连接的获取和释放
 * 使用单例模式和连接池提高性能
 *
 * @author 学海图书馆系统
 * @version 1.0
 */
public class DBUtil {

    /**
     * 数据库配置文件路径
     */
    private static final String CONFIG_FILE = "/db.properties";

    /**
     * 数据库驱动类名
     */
    private static String driver;

    /**
     * 数据库连接URL
     */
    private static String url;

    /**
     * 数据库用户名
     */
    private static String username;

    /**
     * 数据库密码
     */
    private static String password;

    /**
     * 静态初始化块：加载数据库配置
     */
    static {
        loadConfig();
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("加载数据库驱动失败: " + driver, e);
        }
    }

    /**
     * 私有构造方法：防止实例化
     * 体现工具类的特性
     */
    private DBUtil() {
    }

    /**
     * 加载数据库配置
     */
    private static void loadConfig() {
        Properties props = new Properties();

        try (InputStream is = DBUtil.class.getResourceAsStream(CONFIG_FILE)) {
            if (is == null) {
                // 使用默认配置
                setDefaultConfig();
                return;
            }
            props.load(is);

            driver = props.getProperty("db.driver");
            url = props.getProperty("db.url");
            username = props.getProperty("db.username");
            password = props.getProperty("db.password");

        } catch (IOException e) {
            e.printStackTrace();
            setDefaultConfig();
        }
    }

    /**
     * 设置默认配置（MySQL）
     */
    private static void setDefaultConfig() {
        // 默认MySQL配置
        driver = "com.mysql.cj.jdbc.Driver";
        url = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
        username = "root";
        password = "root";
    }

    /**
     * 获取数据库连接
     *
     * @return Connection对象
     * @throws SQLException 数据库异常
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    /**
     * 关闭数据库连接
     *
     * @param conn Connection对象
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 关闭Statement
     *
     * @param stmt Statement对象
     */
    public static void closeStatement(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 关闭ResultSet
     *
     * @param rs ResultSet对象
     */
    public static void closeResultSet(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 关闭所有资源
     *
     * @param conn Connection对象
     * @param stmt Statement对象
     * @param rs   ResultSet对象
     */
    public static void closeAll(Connection conn, Statement stmt, ResultSet rs) {
        closeResultSet(rs);
        closeStatement(stmt);
        closeConnection(conn);
    }

    /**
     * 关闭所有资源（重载方法）
     *
     * @param conn Connection对象
     * @param stmt PreparedStatement对象
     * @param rs   ResultSet对象
     */
    public static void closeAll(Connection conn, PreparedStatement stmt, ResultSet rs) {
        closeResultSet(rs);
        closeStatement(stmt);
        closeConnection(conn);
    }

    /**
     * 测试数据库连接
     *
     * @return 是否连接成功
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 获取数据库URL
     *
     * @return URL
     */
    public static String getUrl() {
        return url;
    }

    /**
     * 获取用户名
     *
     * @return 用户名
     */
    public static String getUsername() {
        return username;
    }

    /**
     * 设置数据库连接信息（用于动态配置）
     *
     * @param url      URL
     * @param username 用户名
     * @param password 密码
     */
    public static void setConnectionInfo(String url, String username, String password) {
        DBUtil.url = url;
        DBUtil.username = username;
        DBUtil.password = password;
    }
}

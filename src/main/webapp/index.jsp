<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>学海图书借阅管理系统</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <!-- 头部导航 -->
        <header class="header">
            <h1>学海图书借阅管理系统</h1>
            <nav class="nav">
                <a href="index.jsp" class="active">首页</a>
                <a href="book/">图书管理</a>
                <a href="borrow/">借还管理</a>
                <a href="reader/">读者管理</a>
                <a href="about.jsp">关于系统</a>
            </nav>
        </header>

        <!-- 主要内容区 -->
        <main class="main">
            <!-- 欢迎横幅 -->
            <section class="banner">
                <h2>欢迎来到学海图书馆</h2>
                <p>信息化管理，便捷借阅体验</p>
            </section>

            <!-- 功能卡片 -->
            <section class="features">
                <div class="feature-card">
                    <h3>📚 图书管理</h3>
                    <p>管理馆藏图书，查询图书信息，维护图书库存</p>
                    <a href="book/" class="btn">进入管理</a>
                </div>

                <div class="feature-card">
                    <h3>👤 读者管理</h3>
                    <p>管理读者信息，维护读者档案，查看借阅权限</p>
                    <a href="reader/" class="btn">进入管理</a>
                </div>

                <div class="feature-card">
                    <h3>📖 借还管理</h3>
                    <p>办理图书借阅和归还，处理续借业务，管理借阅记录</p>
                    <a href="borrow/" class="btn">进入管理</a>
                </div>
            </section>

            <!-- 统计信息 -->
            <section class="stats">
                <h3>系统概况</h3>
                <div class="stat-grid">
                    <div class="stat-item">
                        <span class="stat-label">图书总数</span>
                        <span class="stat-value">${bookCount != null ? bookCount : '-'}</span>
                    </div>
                    <div class="stat-item">
                        <span class="stat-label">读者总数</span>
                        <span class="stat-value">${readerCount != null ? readerCount : '-'}</span>
                    </div>
                    <div class="stat-item">
                        <span class="stat-label">当前借阅</span>
                        <span class="stat-value">${borrowCount != null ? borrowCount : '-'}</span>
                    </div>
                    <div class="stat-item">
                        <span class="stat-label">超期记录</span>
                        <span class="stat-value">${overdueCount != null ? overdueCount : '-'}</span>
                    </div>
                </div>
            </section>
        </main>

        <!-- 页脚 -->
        <footer class="footer">
            <p>&copy; 2024 学海图书借阅管理系统 | 版本 1.0</p>
            <p>@copyright 2026-01-03</p>
        </footer>
    </div>
</body>
</html>

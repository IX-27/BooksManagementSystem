<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>借还书管理 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .borrow-container { max-width: 900px; margin: 20px auto; padding: 20px; }
        .menu-card {
            background: white;
            border-radius: 8px;
            padding: 30px;
            margin: 20px 0;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            text-align: center;
        }
        .quick-borrow {
            background: #4CAF50;
            color: white;
        }
        .form-group { margin: 15px 0; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; }
        .form-group input { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        .btn { padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; color: white; }
        .btn-primary { background-color: #4CAF50; }
        .btn-secondary { background-color: #2196F3; }
        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-top: 20px;
        }
        .menu-item {
            background: #f5f5f5;
            padding: 20px;
            border-radius: 8px;
        }
        .menu-item a {
            text-decoration: none;
            color: #333;
            font-weight: bold;
            display: block;
        }
    </style>
</head>
<body>
    <div class="borrow-container">
        <h1 style="text-align: center; color: #333;">借还书管理</h1>

        <!-- 快速借书 -->
        <div class="menu-card quick-borrow">
            <h2>快速借书</h2>
            <form action="<%= request.getContextPath() %>/borrow" method="post">
                <input type="hidden" name="action" value="borrow">
                <div class="form-group">
                    <label>读者学号：</label>
                    <input type="text" name="readerId" placeholder="请输入学号" required>
                </div>
                <div class="form-group">
                    <label>图书ISBN：</label>
                    <input type="text" name="isbn" placeholder="请输入图书ISBN" required>
                </div>
                <button type="submit" class="btn btn-primary">借书</button>
            </form>
        </div>

        <!-- 功能菜单 -->
        <div class="menu-card">
            <h2>功能菜单</h2>
            <div class="menu-grid">
                <div class="menu-item">
                    <a href="<%= request.getContextPath() %>/borrow/current">当前借阅</a>
                </div>
                <div class="menu-item">
                    <a href="<%= request.getContextPath() %>/borrow/history">历史记录</a>
                </div>
                <div class="menu-item">
                    <a href="<%= request.getContextPath() %>/borrow/overdue">超期管理</a>
                </div>
                <div class="menu-item">
                    <a href="<%= request.getContextPath() %>/book/">图书列表</a>
                </div>
            </div>
        </div>

        <div style="text-align: center; margin-top: 30px;">
            <a href="<%= request.getContextPath() %>/" class="btn btn-secondary">返回首页</a>
        </div>
    </div>
</body>
</html>

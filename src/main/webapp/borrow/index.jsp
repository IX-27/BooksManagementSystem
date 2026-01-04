<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>借还书管理 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .borrow-container {
            max-width: 900px;
            margin: 20px auto;
            padding: 20px;
        }
        .menu-card {
            background: white;
            border-radius: 8px;
            padding: 30px;
            margin: 20px 0;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            text-align: center;
        }
        .menu-card h2 {
            color: #333;
            margin-bottom: 20px;
        }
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
            transition: all 0.3s;
        }
        .menu-item:hover {
            background: #e8f5e9;
            transform: translateY(-5px);
            box-shadow: 0 4px 8px rgba(0,0,0,0.15);
        }
        .menu-item a {
            text-decoration: none;
            color: #333;
            font-weight: bold;
            display: block;
        }
        .menu-item .icon {
            font-size: 40px;
            margin-bottom: 10px;
        }
        .quick-borrow {
            background: #4CAF50;
            color: white;
        }
        .quick-borrow a {
            color: white;
        }
        .quick-borrow:hover {
            background: #45a049;
        }
        .form-group {
            margin: 15px 0;
        }
        .form-group label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        .form-group input {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        .btn {
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
        }
        .btn-primary {
            background-color: #4CAF50;
            color: white;
        }
        .btn-secondary {
            background-color: #2196F3;
            color: white;
        }
    </style>
</head>
<body>
    <div class="borrow-container">
        <h1 style="text-align: center; color: #333;">借还书管理</h1>

        <!-- 快速借书 -->
        <div class="menu-card quick-borrow">
            <h2>快速借书</h2>
            <form action="<c:url value='/borrow'/>" method="post">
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
                    <div class="icon">📚</div>
                    <a href="<c:url value='/borrow/current'/>">当前借阅</a>
                </div>
                <div class="menu-item">
                    <div class="icon">📖</div>
                    <a href="<c:url value='/borrow/history'/>">历史记录</a>
                </div>
                <div class="menu-item">
                    <div class="icon">⚠️</div>
                    <a href="<c:url value='/borrow/overdue'/>">超期管理</a>
                </div>
                <div class="menu-item">
                    <div class="icon">📖</div>
                    <a href="<c:url value='/book/'/>">图书列表</a>
                </div>
            </div>
        </div>

        <div style="text-align: center; margin-top: 30px;">
            <a href="<c:url value='/'/>" class="btn btn-secondary">返回首页</a>
        </div>
    </div>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bookstore.entity.Book" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>图书详情 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .book-detail {
            max-width: 800px;
            margin: 20px auto;
            padding: 20px;
            background: white;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        .detail-header {
            border-bottom: 2px solid #4CAF50;
            padding-bottom: 15px;
            margin-bottom: 20px;
        }
        .detail-header h1 { color: #333; margin: 0; }
        .info-row {
            display: flex;
            margin: 15px 0;
            padding: 10px;
            background: #f9f9f9;
            border-radius: 4px;
        }
        .info-label { font-weight: bold; width: 120px; color: #555; }
        .info-value { flex: 1; color: #333; }
        .status-available { color: green; font-weight: bold; font-size: 18px; }
        .status-unavailable { color: red; font-weight: bold; font-size: 18px; }
        .btn {
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            margin-right: 10px;
            display: inline-block;
            color: white;
        }
        .btn-primary { background-color: #4CAF50; }
        .btn-secondary { background-color: #2196F3; }
        .btn-back { background-color: #999; }
    </style>
</head>
<body>
    <div class="book-detail">
        <%
            Book book = (Book) request.getAttribute("book");
            if (book != null) {
        %>
        <div class="detail-header">
            <h1><%= book.getTitle() %></h1>
        </div>

        <div class="info-row">
            <span class="info-label">ISBN：</span>
            <span class="info-value"><%= book.getIsbn() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">作者：</span>
            <span class="info-value"><%= book.getAuthor() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">出版社：</span>
            <span class="info-value"><%= book.getPublisher() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">分类：</span>
            <span class="info-value"><%= book.getCategory() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">价格：</span>
            <span class="info-value">¥<%= book.getPrice() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">库存数量：</span>
            <span class="info-value"><%= book.getAvailableQuantity() %> / <%= book.getTotalQuantity() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">借阅状态：</span>
            <span class="info-value">
                <%
                    if (book.getAvailableQuantity() > 0) {
                %>
                    <span class="status-available">● 可借阅</span>
                <%
                    } else {
                %>
                    <span class="status-unavailable">● 暂无库存</span>
                <%
                    }
                %>
            </span>
        </div>

        <div style="margin-top: 20px; padding-top: 20px; border-top: 1px solid #ddd;">
            <%
                if (book.getAvailableQuantity() > 0) {
            %>
                <a href="<%= request.getContextPath() %>/borrow/index.jsp" class="btn btn-primary">去借阅</a>
            <%
                }
            %>
            <a href="<%= request.getContextPath() %>/book/" class="btn btn-secondary">返回列表</a>
            <a href="<%= request.getContextPath() %>/">返回首页</a>
        </div>
        <%
            } else {
        %>
        <div style="text-align: center; padding: 40px; color: #999;">
            <h2>图书不存在</h2>
            <p>抱歉，您查找的图书信息不存在。</p>
            <a href="<%= request.getContextPath() %>/book/" class="btn btn-secondary">返回图书列表</a>
        </div>
        <%
            }
        %>
    </div>
</body>
</html>

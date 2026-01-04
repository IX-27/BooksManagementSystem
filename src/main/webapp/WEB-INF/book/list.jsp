<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bookstore.entity.Book" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>图书列表 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .book-list { margin: 20px; }
        .search-form {
            background: #f5f5f5;
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
        }
        .search-form input, .search-form button {
            margin: 5px;
            padding: 8px;
        }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:hover { background-color: #f5f5f5; }
        .btn {
            padding: 8px 15px;
            text-decoration: none;
            border-radius: 4px;
            margin: 2px;
            color: white;
        }
        .btn-view { background-color: #2196F3; }
        .status-available { color: green; font-weight: bold; }
        .status-unavailable { color: red; font-weight: bold; }
    </style>
</head>
<body>
    <div class="container">
        <h1>图书列表</h1>

        <!-- 搜索表单 -->
        <div class="search-form">
            <form action="<%= request.getContextPath() %>/book/search" method="get">
                <input type="text" name="title" placeholder="书名" value="<%= request.getAttribute("title") != null ? request.getAttribute("title") : "" %>">
                <input type="text" name="author" placeholder="作者" value="<%= request.getAttribute("author") != null ? request.getAttribute("author") : "" %>">
                <input type="text" name="category" placeholder="分类" value="<%= request.getAttribute("category") != null ? request.getAttribute("category") : "" %>">
                <button type="submit" class="btn btn-view">搜索</button>
                <a href="<%= request.getContextPath() %>/book/" class="btn" style="background:#999;">显示全部</a>
            </form>
        </div>

        <!-- 图书列表 -->
        <%
            List<Book> books = (List<Book>) request.getAttribute("books");
            if (books != null && !books.isEmpty()) {
        %>
        <table>
            <thead>
                <tr>
                    <th>ISBN</th>
                    <th>书名</th>
                    <th>作者</th>
                    <th>出版社</th>
                    <th>分类</th>
                    <th>价格</th>
                    <th>可借/总数</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (Book book : books) {
                %>
                <tr>
                    <td><%= book.getIsbn() %></td>
                    <td><%= book.getTitle() %></td>
                    <td><%= book.getAuthor() %></td>
                    <td><%= book.getPublisher() %></td>
                    <td><%= book.getCategory() %></td>
                    <td>¥<%= book.getPrice() %></td>
                    <td><%= book.getAvailableQuantity() %>/<%= book.getTotalQuantity() %></td>
                    <td>
                        <%
                            if (book.getAvailableQuantity() > 0) {
                        %>
                            <span class="status-available">可借</span>
                        <%
                            } else {
                        %>
                            <span class="status-unavailable">已借完</span>
                        <%
                            }
                        %>
                    </td>
                    <td>
                        <a href="<%= request.getContextPath() %>/book/detail/<%= book.getIsbn() %>" class="btn btn-view">查看详情</a>
                    </td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
        <%
            } else {
        %>
        <p style="text-align: center; color: #999; padding: 20px;">暂无图书数据</p>
        <%
            }
        %>

        <div style="margin-top: 20px;">
            <a href="<%= request.getContextPath() %>/">返回首页</a>
        </div>
    </div>
</body>
</html>

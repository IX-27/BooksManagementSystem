<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bookstore.entity.BorrowRecord" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>借阅历史 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .page-container { max-width: 1000px; margin: 20px auto; padding: 20px; }
        .search-form { background: #f5f5f5; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .search-form input { padding: 10px; border: 1px solid #ddd; border-radius: 4px; width: 300px; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:hover { background-color: #f5f5f5; }
        .status-returned { color: #4CAF50; font-weight: bold; }
    </style>
</head>
<body>
    <div class="page-container">
        <h1>借阅历史记录</h1>

        <!-- 搜索表单 -->
        <div class="search-form">
            <form action="<%= request.getContextPath() %>/borrow/history" method="get">
                <input type="text" name="readerId" placeholder="请输入读者学号" value="<%= request.getAttribute("readerId") != null ? request.getAttribute("readerId") : "" %>" required>
                <button type="submit" style="padding: 10px 20px; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer;">查询</button>
                <a href="<%= request.getContextPath() %>/borrow/" style="padding: 10px 20px; background: #999; color: white; text-decoration: none; border-radius: 4px; display: inline-block;">返回</a>
            </form>
        </div>

        <!-- 历史记录 -->
        <%
            List<BorrowRecord> records = (List<BorrowRecord>) request.getAttribute("records");
            if (records != null && !records.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        %>
        <table>
            <thead>
                <tr>
                    <th>记录ID</th>
                    <th>读者学号</th>
                    <th>图书ISBN</th>
                    <th>借出日期</th>
                    <th>应还日期</th>
                    <th>归还日期</th>
                    <th>状态</th>
                    <th>罚金</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (BorrowRecord record : records) {
                %>
                <tr>
                    <td><%= record.getRecordId() %></td>
                    <td><%= record.getReaderId() %></td>
                    <td><%= record.getIsbn() %></td>
                    <td><%= record.getBorrowDate() != null ? record.getBorrowDate().format(formatter) : "" %></td>
                    <td><%= record.getDueDate() != null ? record.getDueDate().format(formatter) : "" %></td>
                    <td><%= record.getReturnDate() != null ? record.getReturnDate().format(formatter) : "" %></td>
                    <td><span class="status-returned"><%= record.getStatus().getDescription() %></span></td>
                    <td>
                        <%
                            if (record.getFine() != null && record.getFine().compareTo(java.math.BigDecimal.ZERO) > 0) {
                        %>
                            <span style="color: red;">¥<%= record.getFine() %></span>
                        <%
                            } else {
                        %>
                            ¥0.00
                        <%
                            }
                        %>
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
        <div style="text-align: center; padding: 40px; color: #999;">
            <p>暂无历史记录</p>
        </div>
        <%
            }
        %>

        <div style="margin-top: 20px;">
            <a href="<%= request.getContextPath() %>/borrow/" style="padding: 10px 20px; background: #999; color: white; text-decoration: none; border-radius: 4px;">返回借还书首页</a>
        </div>
    </div>
</body>
</html>

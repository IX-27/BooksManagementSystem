<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bookstore.entity.BorrowRecord" %>
<%@ page import="com.bookstore.entity.Reader" %>
<%@ page import="com.bookstore.entity.BorrowRecord.RecordStatus" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDateTime" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>当前借阅 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .page-container { max-width: 1000px; margin: 20px auto; padding: 20px; }
        .search-form { background: #f5f5f5; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .search-form input { padding: 10px; border: 1px solid #ddd; border-radius: 4px; width: 300px; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:hover { background-color: #f5f5f5; }
        .status-borrowed { color: #2196F3; font-weight: bold; }
        .status-overdue { color: #f44336; font-weight: bold; }
        .reader-info { background: #e3f2fd; padding: 15px; border-radius: 8px; margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class="page-container">
        <h1>当前借阅记录</h1>

        <!-- 搜索表单 -->
        <div class="search-form">
            <form action="<%= request.getContextPath() %>/borrow/current" method="get">
                <input type="text" name="readerId" placeholder="请输入读者学号" value="<%= request.getAttribute("readerId") != null ? request.getAttribute("readerId") : "" %>" required>
                <button type="submit" style="padding: 10px 20px; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer;">查询</button>
                <a href="<%= request.getContextPath() %>/borrow/" style="padding: 10px 20px; background: #999; color: white; text-decoration: none; border-radius: 4px; display: inline-block;">返回</a>
            </form>
        </div>

        <!-- 读者信息 -->
        <%
            Reader reader = (Reader) request.getAttribute("reader");
            if (reader != null) {
        %>
        <div class="reader-info">
            <h3>读者信息</h3>
            <p><strong>姓名：</strong><%= reader.getName() %></p>
            <p><strong>学号：</strong><%= reader.getReaderId() %></p>
            <p><strong>类型：</strong><%= reader.getReaderType().getDescription() %></p>
        </div>
        <%
            }
        %>

        <!-- 借阅记录 -->
        <%
            List<BorrowRecord> records = (List<BorrowRecord>) request.getAttribute("records");
            if (records != null && !records.isEmpty()) {
        %>
        <table>
            <thead>
                <tr>
                    <th>记录ID</th>
                    <th>图书ISBN</th>
                    <th>借出日期</th>
                    <th>应还日期</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <%
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    for (BorrowRecord record : records) {
                %>
                <tr>
                    <td><%= record.getRecordId() %></td>
                    <td><%= record.getIsbn() %></td>
                    <td><%= record.getBorrowDate() != null ? record.getBorrowDate().format(formatter) : "" %></td>
                    <td><%= record.getDueDate() != null ? record.getDueDate().format(formatter) : "" %></td>
                    <td>
                        <%
                            if (record.getStatus() == RecordStatus.OVERDUE) {
                        %>
                            <span class="status-overdue"><%= record.getStatus().getDescription() %></span>
                        <%
                            } else {
                        %>
                            <span class="status-borrowed"><%= record.getStatus().getDescription() %></span>
                        <%
                            }
                        %>
                    </td>
                    <td>
                        <form action="<%= request.getContextPath() %>/borrow" method="post" style="display: inline;">
                            <input type="hidden" name="action" value="return">
                            <input type="hidden" name="recordId" value="<%= record.getRecordId() %>">
                            <button type="submit" style="padding: 8px 15px; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer;" onclick="return confirm('确认归还？')">归还</button>
                        </form>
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
            <p>暂无借阅记录</p>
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

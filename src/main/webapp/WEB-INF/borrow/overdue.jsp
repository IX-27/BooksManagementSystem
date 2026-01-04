<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bookstore.entity.BorrowRecord" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>超期管理 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .page-container { max-width: 1200px; margin: 20px auto; padding: 20px; }
        .alert-box { background: #fff3cd; border-left: 4px solid #ffc107; padding: 15px; margin-bottom: 20px; border-radius: 4px; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #f44336; color: white; }
        tr:hover { background-color: #ffebee; }
        .status-overdue { color: #f44336; font-weight: bold; }
    </style>
</head>
<body>
    <div class="page-container">
        <h1>超期图书管理</h1>

        <div class="alert-box">
            <strong>⚠️ 提示：</strong>以下图书已超过应还日期，请及时通知读者归还！
        </div>

        <!-- 超期记录 -->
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
                    <th>状态</th>
                    <th>操作</th>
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
                    <td style="color: red; font-weight: bold;">已超期</td>
                    <td>
                        <span class="status-overdue"><%= record.getStatus().getDescription() %></span>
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
            <p>✅ 暂无超期记录</p>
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

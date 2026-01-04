<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.bookstore.entity.Reader" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>读者列表 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .reader-list { margin: 20px; }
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
    </style>
</head>
<body>
    <div class="container">
        <h1>读者列表</h1>

        <!-- 读者列表 -->
        <%
            List<Reader> readers = (List<Reader>) request.getAttribute("readers");
            if (readers != null && !readers.isEmpty()) {
        %>
        <table>
            <thead>
                <tr>
                    <th>学号</th>
                    <th>姓名</th>
                    <th>类型</th>
                    <th>已借/最大可借</th>
                    <th>借阅期限</th>
                    <th>联系方式</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (Reader reader : readers) {
                %>
                <tr>
                    <td><%= reader.getReaderId() %></td>
                    <td><%= reader.getName() %></td>
                    <td><%= reader.getReaderType().getDescription() %></td>
                    <td><%= reader.getBorrowedCount() %> / <%= reader.getReaderType().getMaxBorrowCount() %></td>
                    <td><%= reader.getReaderType().getBorrowDays() %>天</td>
                    <td>
                        <%= reader.getPhone() != null ? reader.getPhone() : "" %><br>
                        <%= reader.getEmail() != null ? reader.getEmail() : "" %>
                    </td>
                    <td>
                        <a href="<%= request.getContextPath() %>/reader/detail/<%= reader.getReaderId() %>" class="btn btn-view">查看详情</a>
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
        <p style="text-align: center; color: #999; padding: 20px;">暂无读者数据</p>
        <%
            }
        %>

        <div style="margin-top: 20px;">
            <a href="<%= request.getContextPath() %>/">返回首页</a>
        </div>
    </div>
</body>
</html>

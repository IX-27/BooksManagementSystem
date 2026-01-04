<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bookstore.entity.Reader" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>读者详情 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .reader-detail {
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
        .btn {
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            margin-right: 10px;
            display: inline-block;
            color: white;
        }
        .btn-secondary { background-color: #2196F3; }
        .btn-back { background-color: #999; }
        .btn-borrow { background-color: #4CAF50; }
    </style>
</head>
<body>
    <div class="reader-detail">
        <%
            Reader reader = (Reader) request.getAttribute("reader");
            if (reader != null) {
        %>
        <div class="detail-header">
            <h1><%= reader.getName() %></h1>
        </div>

        <div class="info-row">
            <span class="info-label">学号：</span>
            <span class="info-value"><%= reader.getReaderId() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">姓名：</span>
            <span class="info-value"><%= reader.getName() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">读者类型：</span>
            <span class="info-value"><%= reader.getReaderType().getDescription() %></span>
        </div>

        <div class="info-row">
            <span class="info-label">借阅情况：</span>
            <span class="info-value"><%= reader.getBorrowedCount() %> / <%= reader.getReaderType().getMaxBorrowCount() %> 本</span>
        </div>

        <div class="info-row">
            <span class="info-label">借阅期限：</span>
            <span class="info-value"><%= reader.getReaderType().getBorrowDays() %> 天</span>
        </div>

        <div class="info-row">
            <span class="info-label">电话：</span>
            <span class="info-value"><%= reader.getPhone() != null ? reader.getPhone() : "未设置" %></span>
        </div>

        <div class="info-row">
            <span class="info-label">邮箱：</span>
            <span class="info-value"><%= reader.getEmail() != null ? reader.getEmail() : "未设置" %></span>
        </div>

        <div style="margin-top: 20px; padding-top: 20px; border-top: 1px solid #ddd;">
            <a href="<%= request.getContextPath() %>/borrow/current?readerId=<%= reader.getReaderId() %>" class="btn btn-borrow">查看借阅记录</a>
            <a href="<%= request.getContextPath() %>/reader/" class="btn btn-secondary">返回列表</a>
            <a href="<%= request.getContextPath() %>/" class="btn btn-back">返回首页</a>
        </div>
        <%
            } else {
        %>
        <div style="text-align: center; padding: 40px; color: #999;">
            <h2>读者不存在</h2>
            <p>抱歉，您查找的读者信息不存在。</p>
            <a href="<%= request.getContextPath() %>/reader/" class="btn btn-secondary">返回读者列表</a>
        </div>
        <%
            }
        %>
    </div>
</body>
</html>

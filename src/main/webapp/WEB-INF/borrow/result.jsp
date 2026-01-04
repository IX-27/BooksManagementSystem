<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bookstore.entity.Reader" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>操作结果 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .result-container {
            max-width: 600px;
            margin: 50px auto;
            padding: 30px;
            text-align: center;
        }
        .result-box {
            background: white;
            border-radius: 8px;
            padding: 40px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        .icon { font-size: 60px; margin-bottom: 20px; }
        .message {
            font-size: 18px;
            margin: 20px 0;
            padding: 15px;
            border-radius: 4px;
        }
        .message-success {
            background-color: #d4edda;
            color: #155724;
            border-left: 4px solid #28a745;
        }
        .message-error {
            background-color: #f8d7da;
            color: #721c24;
            border-left: 4px solid #dc3545;
        }
        .btn {
            padding: 12px 25px;
            text-decoration: none;
            border-radius: 4px;
            margin: 10px;
            display: inline-block;
            font-size: 16px;
            color: white;
        }
        .btn-primary { background-color: #4CAF50; }
        .btn-secondary { background-color: #2196F3; }
    </style>
</head>
<body>
    <div class="result-container">
        <div class="result-box">
            <div class="icon">✓</div>

            <%
                String message = (String) request.getAttribute("message");
                boolean isSuccess = message != null && (message.contains("成功") || message.contains("完成"));
            %>
            <div class="message <%= isSuccess ? "message-success" : "message-error" %>">
                <%= message != null ? message : "操作完成" %>
            </div>

            <div style="margin-top: 30px;">
                <a href="<%= request.getContextPath() %>/borrow/" class="btn btn-primary">继续借还书</a>
                <a href="<%= request.getContextPath() %>/book/" class="btn btn-secondary">浏览图书</a>
            </div>

            <div style="margin-top: 20px;">
                <a href="<%= request.getContextPath() %>/" style="color: #666;">返回首页</a>
            </div>
        </div>
    </div>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
        .icon {
            font-size: 60px;
            margin-bottom: 20px;
        }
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
        }
        .btn-primary {
            background-color: #4CAF50;
            color: white;
        }
        .btn-secondary {
            background-color: #2196F3;
            color: white;
        }
        .reader-info {
            background: #e3f2fd;
            padding: 15px;
            border-radius: 4px;
            margin: 20px 0;
            text-align: left;
        }
        .reader-info p {
            margin: 5px 0;
        }
    </style>
</head>
<body>
    <div class="result-container">
        <div class="result-box">
            <div class="icon">✓</div>

            <!-- 操作结果消息 -->
            <c:set var="isSuccess" value="${not empty message && (message.contains('成功') || message.contains('完成'))}"/>
            <div class="message ${isSuccess ? 'message-success' : 'message-error'}">
                ${message}
            </div>

            <!-- 读者信息 -->
            <c:if test="${not empty reader}">
                <div class="reader-info">
                    <h3>读者信息</h3>
                    <p><strong>姓名：</strong>${reader.name}</p>
                    <p><strong>学号：</strong>${reader.readerId}</p>
                    <p><strong>类型：</strong>${reader.readerType.description}</p>
                    <p><strong>已借数量：</strong>${reader.borrowedCount} / ${reader.readerType.maxBorrowCount}</p>
                </div>
            </c:if>

            <!-- 操作按钮 -->
            <div style="margin-top: 30px;">
                <a href="<c:url value='/borrow/'/>" class="btn btn-primary">继续借还书</a>
                <a href="<c:url value='/book/'/>" class="btn btn-secondary">浏览图书</a>
            </div>

            <div style="margin-top: 20px;">
                <a href="<c:url value='/'/>" style="color: #666;">返回首页</a>
            </div>
        </div>
    </div>
</body>
</html>

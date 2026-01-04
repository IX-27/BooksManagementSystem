<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>借阅历史 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .page-container {
            max-width: 1000px;
            margin: 20px auto;
            padding: 20px;
        }
        .search-form {
            background: #f5f5f5;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
        }
        .search-form input {
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            width: 300px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
        tr:hover {
            background-color: #f5f5f5;
        }
        .status-returned {
            color: #4CAF50;
            font-weight: bold;
        }
        .btn {
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            display: inline-block;
        }
        .btn-back {
            background-color: #999;
            color: white;
        }
    </style>
</head>
<body>
    <div class="page-container">
        <h1>借阅历史记录</h1>

        <!-- 搜索表单 -->
        <div class="search-form">
            <form action="<c:url value='/borrow/history'/>" method="get">
                <input type="text" name="readerId" placeholder="请输入读者学号" value="${readerId}" required>
                <button type="submit" class="btn" style="background-color: #4CAF50; color: white;">查询</button>
                <a href="<c:url value='/borrow/'/>" class="btn btn-back">返回</a>
            </form>
        </div>

        <!-- 历史记录 -->
        <c:choose>
            <c:when test="${not empty records}">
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
                        <c:forEach items="${records}" var="record">
                            <tr>
                                <td>${record.recordId}</td>
                                <td>${record.readerId}</td>
                                <td>${record.isbn}</td>
                                <td><fmt:formatDate value="${record.borrowDate}" pattern="yyyy-MM-dd"/></td>
                                <td><fmt:formatDate value="${record.dueDate}" pattern="yyyy-MM-dd"/></td>
                                <td>
                                    <c:if test="${not empty record.returnDate}">
                                        <fmt:formatDate value="${record.returnDate}" pattern="yyyy-MM-dd"/>
                                    </c:if>
                                </td>
                                <td>
                                    <span class="status-returned">${record.status.description}</span>
                                </td>
                                <td>
                                    <c:if test="${not empty record.fine && record.fine > 0}">
                                        <span style="color: red;">¥${record.fine}</span>
                                    </c:if>
                                    <c:if test="${empty record.fine || record.fine == 0}">
                                        ¥0.00
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div style="text-align: center; padding: 40px; color: #999;">
                    <p>暂无历史记录</p>
                </div>
            </c:otherwise>
        </c:choose>

        <div style="margin-top: 20px;">
            <a href="<c:url value='/borrow/'/>" class="btn btn-back">返回借还书首页</a>
        </div>
    </div>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>超期管理 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .page-container {
            max-width: 1200px;
            margin: 20px auto;
            padding: 20px;
        }
        .alert-box {
            background: #fff3cd;
            border-left: 4px solid #ffc107;
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 4px;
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
            background-color: #f44336;
            color: white;
        }
        tr:hover {
            background-color: #ffebee;
        }
        .status-overdue {
            color: #f44336;
            font-weight: bold;
        }
        .btn {
            padding: 8px 15px;
            text-decoration: none;
            border-radius: 4px;
            margin: 2px;
            display: inline-block;
            font-size: 14px;
        }
        .btn-return {
            background-color: #4CAF50;
            color: white;
        }
        .btn-back {
            background-color: #999;
            color: white;
        }
    </style>
</head>
<body>
    <div class="page-container">
        <h1>超期图书管理</h1>

        <div class="alert-box">
            <strong>⚠️ 提示：</strong>以下图书已超过应还日期，请及时通知读者归还！
        </div>

        <!-- 超期记录 -->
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
                            <th>超期天数</th>
                            <th>状态</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${records}" var="record">
                            <c:set var="overdueDays" value="${record.status == 'OVERDUE' ? 1 : 0}"/>
                            <tr>
                                <td>${record.recordId}</td>
                                <td>${record.readerId}</td>
                                <td>${record.isbn}</td>
                                <td><fmt:formatDate value="${record.borrowDate}" pattern="yyyy-MM-dd"/></td>
                                <td><fmt:formatDate value="${record.dueDate}" pattern="yyyy-MM-dd"/></td>
                                <td style="color: red; font-weight: bold;">已超期</td>
                                <td>
                                    <span class="status-overdue">${record.status.description}</span>
                                </td>
                                <td>
                                    <form action="<c:url value='/borrow'/>" method="post" style="display: inline;">
                                        <input type="hidden" name="action" value="return">
                                        <input type="hidden" name="recordId" value="${record.recordId}">
                                        <button type="submit" class="btn btn-return" onclick="return confirm('确认归还？')">归还</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div style="text-align: center; padding: 40px; color: #999;">
                    <p>✅ 暂无超期记录</p>
                </div>
            </c:otherwise>
        </c:choose>

        <div style="margin-top: 20px;">
            <a href="<c:url value='/borrow/'/>" class="btn btn-back">返回借还书首页</a>
        </div>
    </div>
</body>
</html>

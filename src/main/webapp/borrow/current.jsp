<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>当前借阅 - 学海图书借阅管理系统</title>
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
        .status-borrowed {
            color: #2196F3;
            font-weight: bold;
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
        .btn-renew {
            background-color: #FF9800;
            color: white;
        }
        .btn-back {
            background-color: #999;
            color: white;
        }
        .reader-info {
            background: #e3f2fd;
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="page-container">
        <h1>当前借阅记录</h1>

        <!-- 搜索表单 -->
        <div class="search-form">
            <form action="<c:url value='/borrow/current'/>" method="get">
                <input type="text" name="readerId" placeholder="请输入读者学号" value="${readerId}" required>
                <button type="submit" class="btn btn-return">查询</button>
                <a href="<c:url value='/borrow/'/>" class="btn btn-back">返回</a>
            </form>
        </div>

        <!-- 读者信息 -->
        <c:if test="${not empty reader}">
            <div class="reader-info">
                <h3>读者信息</h3>
                <p><strong>姓名：</strong>${reader.name}</p>
                <p><strong>学号：</strong>${reader.readerId}</p>
                <p><strong>类型：</strong>${reader.readerType.description}</p>
                <p><strong>可借数量：</strong>${reader.readerType.maxBorrowCount} 本</p>
                <p><strong>借阅期限：</strong>${reader.readerType.borrowDays} 天</p>
            </div>
        </c:if>

        <!-- 借阅记录 -->
        <c:choose>
            <c:when test="${not empty records}">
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
                        <c:forEach items="${records}" var="record">
                            <tr>
                                <td>${record.recordId}</td>
                                <td>${record.isbn}</td>
                                <td><fmt:formatDate value="${record.borrowDate}" pattern="yyyy-MM-dd"/></td>
                                <td><fmt:formatDate value="${record.dueDate}" pattern="yyyy-MM-dd"/></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${record.status == 'OVERDUE'}">
                                            <span class="status-overdue">${record.status.description}</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="status-borrowed">${record.status.description}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <form action="<c:url value='/borrow'/>" method="post" style="display: inline;">
                                        <input type="hidden" name="action" value="return">
                                        <input type="hidden" name="recordId" value="${record.recordId}">
                                        <button type="submit" class="btn btn-return" onclick="return confirm('确认归还？')">归还</button>
                                    </form>
                                    <form action="<c:url value='/borrow'/>" method="post" style="display: inline;">
                                        <input type="hidden" name="action" value="renew">
                                        <input type="hidden" name="recordId" value="${record.recordId}">
                                        <button type="submit" class="btn btn-renew" onclick="return confirm('确认续借？')">续借</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div style="text-align: center; padding: 40px; color: #999;">
                    <p>暂无借阅记录</p>
                </div>
            </c:otherwise>
        </c:choose>

        <div style="margin-top: 20px;">
            <a href="<c:url value='/borrow/'/>" class="btn btn-back">返回借还书首页</a>
        </div>
    </div>
</body>
</html>

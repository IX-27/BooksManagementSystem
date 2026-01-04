<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>图书列表 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .book-list {
            margin: 20px;
        }
        .search-form {
            background: #f5f5f5;
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
        }
        .search-form input, .search-form select, .search-form button {
            margin: 5px;
            padding: 8px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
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
        .btn {
            padding: 8px 15px;
            text-decoration: none;
            border-radius: 4px;
            margin: 2px;
        }
        .btn-view {
            background-color: #2196F3;
            color: white;
        }
        .status-available {
            color: green;
            font-weight: bold;
        }
        .status-unavailable {
            color: red;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>图书列表</h1>

        <!-- 搜索表单 -->
        <div class="search-form">
            <form action="<c:url value='/book/search'/>" method="get">
                <input type="text" name="title" placeholder="书名" value="${title}">
                <input type="text" name="author" placeholder="作者" value="${author}">
                <input type="text" name="category" placeholder="分类" value="${category}">
                <button type="submit" class="btn btn-view">搜索</button>
                <a href="<c:url value='/book/'/>" class="btn">显示全部</a>
            </form>
        </div>

        <!-- 图书列表 -->
        <c:choose>
            <c:when test="${not empty books}">
                <table>
                    <thead>
                        <tr>
                            <th>ISBN</th>
                            <th>书名</th>
                            <th>作者</th>
                            <th>出版社</th>
                            <th>分类</th>
                            <th>价格</th>
                            <th>可借/总数</th>
                            <th>状态</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${books}" var="book">
                            <tr>
                                <td>${book.isbn}</td>
                                <td>${book.title}</td>
                                <td>${book.author}</td>
                                <td>${book.publisher}</td>
                                <td>${book.category}</td>
                                <td>¥${book.price}</td>
                                <td>${book.availableQuantity}/${book.totalQuantity}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${book.availableQuantity > 0}">
                                            <span class="status-available">可借</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="status-unavailable">已借完</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a href="<c:url value='/book/detail/${book.isbn}'/>" class="btn btn-view">查看详情</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p style="text-align: center; color: #999; padding: 20px;">暂无图书数据</p>
            </c:otherwise>
        </c:choose>

        <div style="margin-top: 20px;">
            <a href="<c:url value='/'/>">返回首页</a>
        </div>
    </div>
</body>
</html>

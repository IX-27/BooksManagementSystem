<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>图书详情 - 学海图书借阅管理系统</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .book-detail {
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
        .detail-header h1 {
            color: #333;
            margin: 0;
        }
        .info-row {
            display: flex;
            margin: 15px 0;
            padding: 10px;
            background: #f9f9f9;
            border-radius: 4px;
        }
        .info-label {
            font-weight: bold;
            width: 120px;
            color: #555;
        }
        .info-value {
            flex: 1;
            color: #333;
        }
        .status-available {
            color: green;
            font-weight: bold;
            font-size: 18px;
        }
        .status-unavailable {
            color: red;
            font-weight: bold;
            font-size: 18px;
        }
        .btn-group {
            margin-top: 20px;
            padding-top: 20px;
            border-top: 1px solid #ddd;
        }
        .btn {
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            margin-right: 10px;
            display: inline-block;
        }
        .btn-primary {
            background-color: #4CAF50;
            color: white;
        }
        .btn-secondary {
            background-color: #2196F3;
            color: white;
        }
        .btn-back {
            background-color: #999;
            color: white;
        }
        .description {
            margin-top: 20px;
            padding: 15px;
            background: #f5f5f5;
            border-radius: 4px;
            line-height: 1.6;
        }
    </style>
</head>
<body>
    <div class="book-detail">
        <c:if test="${not empty book}">
            <div class="detail-header">
                <h1>${book.title}</h1>
            </div>

            <div class="info-row">
                <span class="info-label">ISBN：</span>
                <span class="info-value">${book.isbn}</span>
            </div>

            <div class="info-row">
                <span class="info-label">作者：</span>
                <span class="info-value">${book.author}</span>
            </div>

            <div class="info-row">
                <span class="info-label">出版社：</span>
                <span class="info-value">${book.publisher}</span>
            </div>

            <div class="info-row">
                <span class="info-label">分类：</span>
                <span class="info-value">${book.category}</span>
            </div>

            <div class="info-row">
                <span class="info-label">价格：</span>
                <span class="info-value">¥${book.price}</span>
            </div>

            <div class="info-row">
                <span class="info-label">库存数量：</span>
                <span class="info-value">${book.availableQuantity} / ${book.totalQuantity}</span>
            </div>

            <div class="info-row">
                <span class="info-label">借阅状态：</span>
                <span class="info-value">
                    <c:choose>
                        <c:when test="${book.availableQuantity > 0}">
                            <span class="status-available">● 可借阅</span>
                        </c:when>
                        <c:otherwise>
                            <span class="status-unavailable">● 暂无库存</span>
                        </c:otherwise>
                    </c:choose>
                </span>
            </div>

            <c:if test="${not empty book.description}">
                <div class="description">
                    <strong>图书简介：</strong><br>
                    ${book.description}
                </div>
            </c:if>

            <div class="btn-group">
                <c:if test="${book.availableQuantity > 0}">
                    <a href="<c:url value='/borrow/create?isbn=${book.isbn}'/>" class="btn btn-primary">立即借阅</a>
                </c:if>
                <a href="<c:url value='/book/'/>" class="btn btn-secondary">返回列表</a>
                <a href="<c:url value='/'/>" class="btn btn-back">返回首页</a>
            </div>
        </c:if>

        <c:if test="${empty book}">
            <div style="text-align: center; padding: 40px; color: #999;">
                <h2>图书不存在</h2>
                <p>抱歉，您查找的图书信息不存在。</p>
                <a href="<c:url value='/book/'/>" class="btn btn-secondary">返回图书列表</a>
            </div>
        </c:if>
    </div>
</body>
</html>

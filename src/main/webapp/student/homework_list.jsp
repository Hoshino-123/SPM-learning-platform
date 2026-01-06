<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>作业列表</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        table {
            width: 100%;
            background: white;
            border-collapse: collapse;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        table thead {
            background: #f8f9fa;
            border-bottom: 2px solid #ddd;
        }

        table th {
            padding:  15px;
            text-align:  left;
            font-weight: bold;
            color: #333;
        }

        table td {
            padding: 15px;
            border-bottom:  1px solid #eee;
        }

        table tr:hover {
            background:  #f9f9f9;
        }

        .action-links {
            display: flex;
            gap: 10px;
        }

        .action-links a {
            padding: 6px 12px;
            border-radius: 4px;
            text-decoration: none;
            font-size: 14px;
            transition: background 0.3s;
            background: #007bff;
            color: white;
        }

        .action-links a:hover {
            background: #0056b3;
        }

        .empty-message {
            text-align: center;
            padding: 40px;
            color: #999;
            background: white;
            border-radius: 8px;
        }
    </style>
</head>
<body>
<div class="navbar">
    <h2>📚 SPM学习平台</h2>
    <div class="nav-links">
        <span>欢迎, ${sessionScope.user.username}</span>
        <a href="${pageContext.request.contextPath}/logout">登出</a>
    </div>
</div>

<div class="container">
    <div class="header">
        <h1>我的作业</h1>
        <a href="${pageContext.request.contextPath}/student/main.jsp">← 返回主页</a>
    </div>

    <c:if test="${empty homeworks}">
        <div class="empty-message">
            <p>暂无作业</p>
        </div>
    </c:if>

    <c:if test="${not empty homeworks}">
        <table>
            <thead>
            <tr>
                <th>标题</th>
                <th>发布者</th>
                <th>发布时间</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="homework" items="${homeworks}">
                <tr>
                    <td>${homework.title}</td>
                    <td>${homework.teacherName}</td>
                    <td>${homework.publishTime}</td>
                    <td>
                        <div class="action-links">
                            <a href="${pageContext.request.contextPath}/homework?action=detail&id=${homework.id}">查看详情</a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>
</div>
</body>
</html>
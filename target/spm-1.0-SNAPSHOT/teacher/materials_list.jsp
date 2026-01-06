<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>管理资料</title>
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
            background: #f9f9f9;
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
        }

        .edit-btn {
            background: #ffc107;
            color: white;
        }

        .edit-btn:hover {
            background: #e0a800;
        }

        .delete-btn {
            background: #dc3545;
            color: white;
        }

        .delete-btn:hover {
            background: #c82333;
        }

        .empty-message {
            text-align: center;
            padding: 40px;
            color: #999;
            background: white;
            border-radius: 8px;
        }

        .type-badge {
            display: inline-block;
            padding: 4px 8px;
            border-radius: 4px;
            font-size: 12px;
            font-weight: bold;
        }

        .type-badge.document {
            background: #e2f0ff;
            color: #0056b3;
        }

        .type-badge.video {
            background: #fff3cd;
            color: #856404;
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
        <h1>管理资料</h1>
        <a href="${pageContext.request.contextPath}/teacher/main.jsp">← 返回主页</a>
    </div>

    <c:if test="${empty materials}">
        <div class="empty-message">
            <p>暂无资料</p>
        </div>
    </c:if>

    <c:if test="${not empty materials}">
        <table>
            <thead>
            <tr>
                <th>标题</th>
                <th>类型</th>
                <th>上传时间</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="material" items="${materials}">
                <tr>
                    <td>${material.title}</td>
                    <td><span class="type-badge ${material.fileType}">${material.fileType == 'document' ? '文档' : '视频'}</span></td>
                    <td>${material.uploadTime}</td>
                    <td>
                        <div class="action-links">
                            <a class="edit-btn" href="${pageContext.request.contextPath}/material?action=edit&id=${material.id}">编辑</a>
                            <a class="delete-btn" href="${pageContext.request.contextPath}/material?action=delete&id=${material.id}" onclick="return confirm('确定删除此资料吗？')">删除</a>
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
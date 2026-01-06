<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>资料列表</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        .filter-buttons {
            background: white;
            padding: 20px;
            border-radius:  8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            display: flex;
            gap: 10px;
            flex-wrap: wrap;
        }

        .filter-buttons a, .filter-buttons button {
            padding: 10px 20px;
            border-radius: 4px;
            text-decoration: none;
            border: 2px solid #ddd;
            background: white;
            color: #333;
            cursor: pointer;
            transition: all 0.3s;
            font-size: 14px;
            font-weight: 500;
        }

        .filter-buttons a:hover, .filter-buttons button:hover {
            border-color: #667eea;
            color: #667eea;
        }

        .filter-buttons a.active, .filter-buttons button.active {
            background: #667eea;
            color:  white;
            border-color:  #667eea;
        }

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
            text-align: left;
            font-weight: bold;
            color:  #333;
        }

        table td {
            padding: 15px;
            border-bottom: 1px solid #eee;
        }

        table tr:hover {
            background: #f9f9f9;
        }

        .material-title {
            color: #667eea;
            text-decoration: none;
            font-weight: 500;
            cursor: pointer;
        }

        .material-title:hover {
            text-decoration: underline;
        }

        .type-badge {
            display: inline-block;
            padding: 4px 12px;
            border-radius: 20px;
            font-size:  12px;
            font-weight:  bold;
            white-space: nowrap;
        }

        .type-badge.document {
            background: #e3f2fd;
            color: #1976d2;
        }

        .type-badge.video {
            background: #f3e5f5;
            color: #7b1fa2;
        }

        .action-links {
            display: flex;
            gap: 10px;
        }

        .action-links a {
            padding:  6px 12px;
            border-radius: 4px;
            text-decoration: none;
            font-size: 14px;
            transition: background 0.3s;
        }

        .download-btn {
            background: #28a745;
            color:  white;
        }

        .download-btn:hover {
            background: #218838;
        }

        .comment-btn {
            background: #007bff;
            color: white;
        }

        .comment-btn:hover {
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
        <span>欢迎, ${sessionScope.user. username}</span>
        <a href="${pageContext.request.contextPath}/logout">登出</a>
    </div>
</div>

<div class="container">
    <div class="header">
        <h1>资料列表</h1>
        <a href="${pageContext.request. contextPath}/student/main.jsp">← 返回主页</a>
    </div>

    <!-- ⭐ 新增：过滤按钮 -->
    <div class="filter-buttons">
        <a href="${pageContext.request.contextPath}/material?action=list"
           <c:if test="${empty type}">class="active"</c:if>>
            📚 全部资料
        </a>
        <a href="${pageContext.request.contextPath}/material?action=list&type=document"
           <c:if test="${type == 'document'}">class="active"</c:if>>
            📄 文档
        </a>
        <a href="${pageContext.request.contextPath}/material?action=list&type=video"
           <c:if test="${type == 'video'}">class="active"</c:if>>
            🎥 视频
        </a>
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
                <th>上传者</th>
                <th>上传时间</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="material" items="${materials}">
                <tr>
                    <td>
                        <!-- ⭐ 修改：添加 type 参数，点击进入详情页 -->
                        <a class="material-title" href="${pageContext.request.contextPath}/material?action=detail&id=${material.id}&type=${type}">
                                ${material.title}
                        </a>
                    </td>
                    <td>
                        <!-- ⭐ 新增：显示资料类型 -->
                        <span class="type-badge ${material.fileType}">
                            <c:if test="${material.fileType == 'document'}">📄 文档</c:if>
                            <c:if test="${material.fileType == 'video'}">🎥 视频</c:if>
                        </span>
                    </td>
                    <td>${material.uploaderName}</td>
                    <td>${material. uploadTime}</td>
                    <td>
                        <div class="action-links">
                            <a class="download-btn" href="${pageContext.request. contextPath}/download?type=material&id=${material.id}">
                                ⬇️ 下载
                            </a>
                            <!-- ⭐ 修改：添加 type 参数 -->
                            <a class="comment-btn" href="${pageContext.request.contextPath}/material?action=detail&id=${material. id}&type=${type}">
                                💬 详情
                            </a>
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
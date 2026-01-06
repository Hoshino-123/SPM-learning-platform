<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>资料详情</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        .material-info {
            background: white;
            padding: 30px;
            border-radius:  8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .material-info h2 {
            color: #333;
            margin-bottom: 15px;
        }

        .material-info p {
            color: #666;
            margin-bottom: 10px;
            line-height: 1.6;
        }

        .material-info . meta {
            color: #999;
            font-size: 14px;
            margin-top: 15px;
            padding-top: 15px;
            border-top:  1px solid #eee;
        }

        .action-buttons {
            display: flex;
            gap: 10px;
            margin-top: 15px;
        }

        .download-btn, .comment-btn {
            display: inline-block;
            padding: 10px 20px;
            border-radius: 4px;
            text-decoration: none;
            transition: background 0.3s;
            color: white;
            cursor: pointer;
            border: none;
            font-size: 14px;
        }

        .download-btn {
            background: #28a745;
        }

        .download-btn:hover {
            background: #218838;
        }

        .comment-btn {
            background: #007bff;
        }

        .comment-btn:hover {
            background: #0056b3;
        }

        .video-container {
            margin: 20px 0;
            background: #000;
            border-radius: 8px;
            overflow: hidden;
        }

        video {
            width: 100%;
            height: auto;
            display: block;
        }

        .comments-section {
            background: white;
            padding: 30px;
            border-radius:  8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .comments-section h3 {
            color: #333;
            margin-bottom: 20px;
        }

        .comment-list {
            list-style:  none;
        }

        .comment-item {
            padding: 15px;
            background: #f9f9f9;
            border-radius: 4px;
            margin-bottom: 10px;
            border-left:  3px solid #667eea;
        }

        .comment-header {
            display: flex;
            justify-content: space-between;
            margin-bottom: 10px;
            color: #999;
            font-size: 14px;
        }

        .comment-author {
            font-weight: bold;
            color: #333;
        }

        .comment-content {
            color: #555;
            line-height: 1.6;
        }

        .empty-message {
            text-align: center;
            padding: 20px;
            color: #999;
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
        <h1>📄 资料详情</h1>
        <div class="header-buttons">
            <!-- ⭐ 修改：保留 type 参数 -->
            <c:if test="${not empty type}">
                <a href="${pageContext.request.contextPath}/material?action=list&type=${type}">
                    ← 返回${type == 'video' ? '视频' : '文档'}列表
                </a>
            </c:if>
            <c:if test="${empty type}">
                <a href="${pageContext.request.contextPath}/material?action=list">
                    ← 返回资料列表
                </a>
            </c:if>
        </div>
    </div>

    <div class="material-info">
        <h2>${material.title}</h2>
        <p>${material.description}</p>

        <!-- ⭐ 视频在线播放 -->
        <c:if test="${material.fileType == 'video'}">
            <div class="video-container">
                <video controls>
                    <source src="${pageContext.request.contextPath}/download?type=material&id=${material.id}&action=play" type="video/mp4">
                    你的浏览器不支持视频播放。
                </video>
            </div>
        </c:if>

        <div class="action-buttons">
            <a class="download-btn" href="${pageContext.request.contextPath}/download?type=material&id=${material.id}&action=download">
                ⬇️ 下载${material.fileType == 'video' ? '视频' : '资料'}
            </a>
            <a class="comment-btn" href="${pageContext.request. contextPath}/comment?action=list&id=${material.id}">
                💬 查看评论
            </a>
        </div>

        <div class="meta">
            <p>发布者: ${material.uploaderName}</p>
            <p>上传时间: ${material.uploadTime}</p>
        </div>
    </div>

    <div class="comments-section">
        <h3>💬 最新评论</h3>

        <c:if test="${empty comments}">
            <div class="empty-message">
                <p>暂无评论，<a href="${pageContext.request. contextPath}/comment?action=list&id=${material.id}" style="color: #667eea;">点击去评论</a></p>
            </div>
        </c:if>

        <c:if test="${not empty comments}">
        <ul class="comment-list">
            <!-- 只显示最新的3条评论 -->
            <c:forEach var="comment" items="${comments}" begin="0" end="2">
            <li class="comment-item">
                <div class="comment-header">
                    <span class="comment-author">👤 ${comment.userName}</span>
                    <span>⏰ ${comment.commentTime}</span>
                </div>
                <div class="comment-content">${comment.content}</div>
            </li>
            </c:forEach>
        </ul>
        <c:if test="${comments.size() > 3}">
            <div style="text-align: center; margin-top: 15px;">
                <a href="${pageContext.request.contextPath}/comment?action=list&id=${material.id}" style="color: #667eea; text-decoration: none;">
                    查看全部评论 (${comments.size()}) →
                </a>
            </div>
        </c:if>
        </c:if>
    </div>
</div>
</body>
</html>
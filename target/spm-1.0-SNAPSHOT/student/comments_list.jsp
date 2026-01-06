<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>评论</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        .material-info {
            background: white;
            padding: 20px;
            border-radius:  8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .material-info h2 {
            color: #333;
            margin-bottom: 10px;
        }

        .material-info p {
            color: #666;
            margin-bottom: 8px;
            line-height:  1.6;
        }

        .comment-form {
            background: white;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .comment-form h3 {
            color: #333;
            margin-bottom:  15px;
        }

        .comments-section {
            background: white;
            padding: 20px;
            border-radius:  8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .comments-section h3 {
            color: #333;
            margin-bottom: 15px;
        }

        .comment-list {
            list-style: none;
        }

        .comment-item {
            padding: 15px;
            background: #f9f9f9;
            border-radius: 4px;
            margin-bottom: 10px;
            border-left: 3px solid #667eea;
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
            color:  #333;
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
        <h1>📝 评论</h1>
        <div class="header-buttons">
            <!-- ⭐ 修改：保留 type 参数 -->
            <a href="${pageContext.request.contextPath}/material?action=detail&id=${material.id}">
                ← 返回资料详情
            </a>
            <c:if test="${not empty type}">
                <a href="${pageContext.request.contextPath}/material?action=list&type=${type}">
                    ← 返回${type == 'video' ? '视频' : '文档'}列表
                </a>
            </c:if>
        </div>
    </div>

    <c:if test="${not empty material}">
    <div class="material-info">
        <h2>${material.title}</h2>
        <p>${material.description}</p>
        <p style="color: #999; font-size: 12px; margin-top: 10px;">
            发布者: ${material.uploaderName} | 时间: ${material.uploadTime}
        </p>
    </div>
    </c:if>

    <div class="comment-form">
        <h3>📝 发表评论</h3>
        <form method="post" action="${pageContext.request.contextPath}/comment?action=add&materialId=${material.id}">
            <div class="form-group">
                <label for="content">你的评论</label>
                <textarea id="content" name="content" required placeholder="请输入你的评论..."></textarea>
            </div>
            <div class="form-group">
                <button type="submit">发表评论</button>
            </div>
        </form>
    </div>

    <div class="comments-section">
        <h3>💬 所有评论（${not empty comments ? comments.size() : 0}）</h3>

        <c:if test="${empty comments}">
            <div class="empty-message">
                <p>暂无评论，来发表第一条评论吧！</p>
            </div>
        </c:if>

        <c:if test="${not empty comments}">
            <ul class="comment-list">
                <c:forEach var="comment" items="${comments}">
                    <li class="comment-item">
                        <div class="comment-header">
                            <span class="comment-author">👤 ${comment.userName}</span>
                            <span>⏰ ${comment.commentTime}</span>
                        </div>
                        <div class="comment-content">${comment.content}</div>
                    </li>
                </c:forEach>
            </ul>
            </c:if>
    </div>
</div>
</body>
</html>
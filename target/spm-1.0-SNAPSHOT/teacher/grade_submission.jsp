<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>批改作业</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        .submission-info {
            padding: 20px;
            background: #f9f9f9;
            border-radius: 4px;
            margin-bottom:  20px;
        }

        .submission-info p {
            margin-bottom: 10px;
            color: #666;
        }

        .download-link {
            display: inline-block;
            margin-top: 10px;
            padding: 8px 15px;
            background: #28a745;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            transition: background 0.3s;
        }

        .download-link:hover {
            background: #218838;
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
        <h1>批改作业</h1>

        <a href="javascript:history.back()">← 返回上一页</a>
    </div>

    <div class="form-container">
        <div class="submission-info">
            <p><strong>学生：</strong> ${submission. studentName}</p>
            <p><strong>提交时间：</strong> ${submission.submitTime}</p>
            <c:if test="${not empty submission. filePath}">
                <a class="download-link" href="${pageContext.request.contextPath}/download?type=submission&id=${submission.id}">
                    ⬇️ 下载学生提交
                </a>
            </c:if>
        </div>


        <form method="post" action="${pageContext.request.contextPath}/submission?action=grade">
            <input type="hidden" name="submissionId" value="${submission.id}">

            <div class="form-group">
                <label for="score">成绩 (0-100) *</label>
                <input type="number" id="score" name="score" min="0" max="100" required value="${not empty submission.score ? submission.score : ''}">
            </div>

            <div class="form-group">
                <label for="feedback">评语</label>
                <textarea id="feedback" name="feedback">${not empty submission.feedback ? submission.feedback : ''}</textarea>
            </div>

            <div class="form-group">
                <button type="submit">提交批改</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
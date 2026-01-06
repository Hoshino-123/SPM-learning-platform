<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>修改提交</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        .submission-info {
            padding: 15px;
            background: #f9f9f9;
            border-radius: 4px;
            margin-bottom: 20px;
        }

        .submission-info p {
            margin-bottom: 10px;
            color: #666;
        }

        .submission-content {
            background: #f0f8ff;
            padding:  10px;
            border-radius:  4px;
            border-left: 3px solid #007bff;
            white-space: pre-wrap;
            word-wrap: break-word;
        }

        .file-info {
            background: #f9f9f9;
            padding: 10px;
            border-radius: 4px;
            margin-top: 10px;
            font-size: 14px;
            color: #666;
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
        <h1>修改提交</h1>
        <a href="javascript:history.back()">← 返回</a>
    </div>

    <div class="form-container">
        <div class="submission-info">
            <p><strong>当前提交内容：</strong></p>

            <c:if test="${not empty submission.content}">
                <p>文字部分：</p>
                <div class="submission-content">${submission.content}</div>
            </c:if>

            <c:if test="${not empty submission.filePath}">
                <div class="file-info">
                    📎 已上传文件，可以下载：
                    <a href="${pageContext.request.contextPath}/download?type=submission&id=${submission.id}">下载当前文件</a>
                </div>
            </c:if>

            <c:if test="${empty submission.content && empty submission.filePath}">
                <p style="color: #999;">暂无提交内容</p>
            </c:if>
        </div>

        <form method="post" action="${pageContext.request.contextPath}/submission?action=update" enctype="multipart/form-data">
            <input type="hidden" name="submissionId" value="${submission.id}">

            <div class="form-group">
                <label for="content">修改作业内容</label>
                <textarea id="content" name="content" placeholder="输入或修改你的作业内容">${not empty submission.content ? submission.content : ''}</textarea>
            </div>

            <div class="form-group">
                <label for="file">重新上传文件（可选，不选则保留原文件）</label>
                <input type="file" id="file" name="file" onchange="validateFile()">
                <small style="color: #999;">文件大小不超过100MB</small>
                <div id="fileSizeError" style="margin-top: 5px;"></div>
            </div>

            <div class="form-group">
                <button type="submit">保存修改</button>
            </div>
        </form>
    </div>
</div>
<script src="${pageContext.request.contextPath}/js/utils.js"></script>
<script>
    validateFileInput('file', 'fileSizeError', 'button[type="submit"]');
</script>
</body>
</html>
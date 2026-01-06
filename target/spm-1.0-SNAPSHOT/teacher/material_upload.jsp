<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>发布资料</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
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
        <h1>发布资料</h1>
        <a href="${pageContext.request.contextPath}/teacher/main.jsp">← 返回主页</a>
    </div>

    <div class="form-container">
        <c:if test="${not empty message}">
            <div class="message success">${message}</div>
        </c:if>

        <c:if test="${not empty error}">
            <div class="message error">${error}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/material?action=upload" enctype="multipart/form-data">
            <div class="form-group">
                <label for="title">资料标题 *</label>
                <input type="text" id="title" name="title" required>
            </div>

            <div class="form-group">
                <label for="description">资料描述</label>
                <textarea id="description" name="description"></textarea>
            </div>

            <div class="form-group">
                <label for="fileType">资料类型 *</label>
                <select id="fileType" name="fileType" required>
                    <option value="">-- 请选择 --</option>
                    <option value="document">文档</option>
                    <option value="video">视频</option>
                </select>
            </div>

            <div class="form-group">
                <label for="file">选择文件 *</label>
                <input type="file" id="file" name="file" required onchange="validateFile()">
                <small style="color: #999;">文件大小不超过100MB</small>
                <div id="fileSizeError" style="margin-top: 5px;"></div>
            </div>

            <div class="form-group">
                <button type="submit">发布资料</button>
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
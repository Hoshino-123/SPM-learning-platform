<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>编辑资料</title>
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
        <h1>编辑资料</h1>
        <a href="${pageContext.request.contextPath}/material?action=teacher_list">← 返回资料列表</a>
    </div>

    <div class="form-container">
        <c:if test="${not empty message}">
            <div class="message success">${message}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/material?action=update">
            <input type="hidden" name="id" value="${material.id}">

            <div class="form-group">
                <label for="title">资料标题 *</label>
                <input type="text" id="title" name="title" value="${material.title}" required>
            </div>

            <div class="form-group">
                <label for="description">资料描述</label>
                <textarea id="description" name="description">${material.description}</textarea>
            </div>

            <div class="form-group">
                <label>资料类型</label>
                <input type="text" value="${material.fileType == 'document' ? '文档' : '视频'}" readonly>
            </div>

            <div class="form-group">
                <label>当前文件</label>
                <input type="text" value="${material.filePath}" readonly>
            </div>

            <div class="form-group">
                <button type="submit">保存更改</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
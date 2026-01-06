<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>编辑作业</title>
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
        <h1>编辑作业</h1>
        <a href="${pageContext.request.contextPath}/homework?action=teacher_list">← 返回作业列表</a>
    </div>

    <div class="form-container">
        <c:if test="${not empty message}">
            <div class="message success">${message}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/homework?action=update">
            <input type="hidden" name="id" value="${homework.id}">

            <div class="form-group">
                <label for="title">作业标题 *</label>
                <input type="text" id="title" name="title" value="${homework.title}" required>
            </div>

            <div class="form-group">
                <label for="description">作业描述 *</label>
                <textarea id="description" name="description" required>${homework.description}</textarea>
            </div>

            <div class="form-group">
                <label>当前附件</label>
                <c:if test="${not empty homework. filePath}">
                    <input type="text" value="${homework.filePath}" readonly>
                </c:if>
                <c:if test="${empty homework.filePath}">
                    <input type="text" value="无附件" readonly>
                </c:if>
            </div>

            <div class="form-group">
                <button type="submit">保存更改</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
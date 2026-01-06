<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>发布作业</title>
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
    <h1>发布作业</h1>
    <a href="${pageContext.request.contextPath}/teacher/main.jsp">← 返回主页</a>
  </div>

  <div class="form-container">
    <c:if test="${not empty message}">
      <div class="message success">${message}</div>
    </c:if>

    <c:if test="${not empty error}">
      <div class="message error">${error}</div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/homework?action=publish" enctype="multipart/form-data">
      <div class="form-group">
        <label for="title">作业标题 *</label>
        <input type="text" id="title" name="title" required>
      </div>

      <div class="form-group">
        <label for="description">作业描述 *</label>
        <textarea id="description" name="description" required></textarea>
      </div>

      <div class="form-group">
        <label for="file">上传附件（可选）</label>
        <input type="file" id="file" name="file" onchange="validateFile()">
        <small style="color: #999;">文件大小不超过100MB</small>
        <div id="fileSizeError" style="margin-top: 5px;"></div>
      </div>

      <div class="form-group">
        <button type="submit">发布作业</button>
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
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>学生评论 - SPM学习平台</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
  <style>
    .stats {
      background: white;
      padding: 20px;
      border-radius: 8px;
      margin-bottom: 20px;
      box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
      gap: 15px;
    }

    .stat-item {
      text-align: center;
      padding: 15px;
      background: #f9f9f9;
      border-radius: 4px;
      border-left:  3px solid #667eea;
    }

    .stat-number {
      font-size: 32px;
      font-weight: bold;
      color: #667eea;
    }

    .stat-label {
      color: #999;
      font-size: 14px;
      margin-top: 5px;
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
      text-align:  left;
      font-weight:  bold;
      color: #333;
    }

    table td {
      padding: 15px;
      border-bottom:  1px solid #eee;
    }

    table tr:hover {
      background: #f9f9f9;
    }

    .comment-preview {
      max-width: 300px;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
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
    <span>欢迎, ${sessionScope.user.username}</span>
    <a href="${pageContext.request.contextPath}/logout">登出</a>
  </div>
</div>

<div class="container">
  <div class="header">
    <h1>📝 学生评论</h1>
    <a href="${pageContext.request.contextPath}/teacher/main.jsp">← 返回主页</a>
  </div>

  <div class="stats">
    <div class="stat-item">
      <div class="stat-number">${materials.size()}</div>
      <div class="stat-label">发布的资料</div>
    </div>
    <div class="stat-item">
      <div class="stat-number">${not empty comments ? comments.size() : 0}</div>
      <div class="stat-label">收到的评论</div>
    </div>
  </div>

  <c:if test="${empty comments}">
    <div class="empty-message">
      <p>暂无学生评论</p>
    </div>
  </c:if>

  <c:if test="${not empty comments}">
  <table>
    <thead>
    <tr>
      <th>评论者</th>
      <th>评论内容</th>
      <th>资料</th>
      <th>评论时间</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="comment" items="${comments}">
    <tr>
      <td>${comment.userName}</td>
      <td>
        <div class="comment-preview" title="${comment.content}">
            ${comment.content}
        </div>
      </td>
      <td>
        <c:forEach var="material" items="${materials}">
        <c:if test="${material.id == comment.materialId}">
            ${material.title}
          </c:if>
          </c:forEach>
      </td>
      <td>${comment.commentTime}</td>
    </tr>
    </c:forEach>
    </tbody>
  </table>
  </c:if>
</div>
</body>
</html>
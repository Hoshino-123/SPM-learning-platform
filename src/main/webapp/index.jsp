<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>SPM学习平台 - 登录</title>
  <style>
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
    }

    body {
      font-family:  Arial, sans-serif;
      background:  linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 100vh;
    }

    .login-container {
      width: 100%;
      max-width: 400px;
      background: white;
      padding: 40px;
      border-radius: 8px;
      box-shadow:  0 10px 25px rgba(0, 0, 0, 0.2);
    }

    .login-container h1 {
      text-align:  center;
      margin-bottom: 30px;
      color: #333;
      font-size: 28px;
    }

    .form-group {
      margin-bottom: 20px;
    }

    .form-group label {
      display: block;
      margin-bottom: 8px;
      color: #555;
      font-weight: 500;
    }

    .form-group input,
    .form-group select {
      width: 100%;
      padding: 12px;
      border: 1px solid #ddd;
      border-radius: 4px;
      font-size: 16px;
    }

    .form-group input:focus,
    .form-group select:focus {
      outline: none;
      border-color: #667eea;
      box-shadow: 0 0 5px rgba(102, 126, 234, 0.3);
    }

    .form-group button {
      width: 100%;
      padding:  12px;
      background:  linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      color: white;
      border: none;
      border-radius: 4px;
      font-size: 16px;
      font-weight: bold;
      cursor: pointer;
      transition: transform 0.2s;
    }

    .form-group button:hover {
      transform: translateY(-2px);
    }

    .error-message {
      background-color: #f8d7da;
      color: #721c24;
      padding: 12px;
      border-radius:  4px;
      margin-bottom: 20px;
      display: none;
    }

    .error-message.show {
      display: block;
    }

    .info-text {
      text-align: center;
      color: #999;
      font-size: 12px;
      margin-top: 20px;
    }
  </style>
</head>
<body>
<div class="login-container">
  <h1>📚 SPM学习平台</h1>

  <c:if test="${not empty error}">
    <div class="error-message show">${error}</div>
  </c:if>

  <form method="post" action="${pageContext.request.contextPath}/login">
    <div class="form-group">
      <label for="username">用户名</label>
      <input type="text" id="username" name="username" required autofocus>
    </div>

    <div class="form-group">
      <label for="password">密码</label>
      <input type="password" id="password" name="password" required>
    </div>

    <div class="form-group">
      <label for="role">用户角色</label>
      <select id="role" name="role" required>
        <option value="student">学生</option>
        <option value="teacher">教师</option>
      </select>
    </div>

    <div class="form-group">
      <button type="submit">登录</button>
    </div>
  </form>

  <div class="info-text">
    <p style="margin-top: 20px;">
      <a href="${pageContext.request.contextPath}/register" style="color: #667eea; text-decoration: none;">没有账户？点击注册</a>
    </p>
  </div>

</div>
</body>
</html>
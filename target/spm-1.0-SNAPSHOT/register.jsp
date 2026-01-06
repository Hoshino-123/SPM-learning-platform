<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户注册 - SPM学习平台</title>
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

        .register-container {
            width: 100%;
            max-width: 450px;
            background: white;
            padding: 40px;
            border-radius: 8px;
            box-shadow:  0 10px 25px rgba(0, 0, 0, 0.2);
        }

        .register-container h1 {
            text-align:  center;
            margin-bottom: 30px;
            color: #333;
            font-size: 28px;
        }

        .message {
            padding: 12px;
            border-radius: 4px;
            margin-bottom: 20px;
            display: none;
        }

        .message.error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
            display: block;
        }

        .message.success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
            display: block;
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

        .form-group button:active {
            transform: translateY(0);
        }

        .login-link {
            text-align: center;
            margin-top: 20px;
            color: #666;
        }

        .login-link a {
            color: #667eea;
            text-decoration: none;
            font-weight: bold;
        }

        .login-link a:hover {
            text-decoration: underline;
        }

        .password-strength {
            margin-top: 5px;
            font-size:  12px;
            color: #999;
        }
    </style>
</head>
<body>
<div class="register-container">
    <h1>📝 用户注册</h1>

    <c:if test="${not empty error}">
        <div class="message error">${error}</div>
        </c:if>

        <c:if test="${not empty message}">
        <div class="message success">${message}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/register">
            <div class="form-group">
                <label for="username">用户名 <span style="color: red;">*</span></label>
                <input type="text" id="username" name="username" required autofocus placeholder="请输入用户名">
            </div>

            <div class="form-group">
                <label for="password">密码 <span style="color:  red;">*</span></label>
                <input type="password" id="password" name="password" required placeholder="请输入密码（至少6位）">
                <div class="password-strength">密码长度至少6位</div>
            </div>

            <div class="form-group">
                <label for="confirmPassword">确认密码 <span style="color: red;">*</span></label>
                <input type="password" id="confirmPassword" name="confirmPassword" required placeholder="请再次输入密码">
            </div>

            <div class="form-group">
                <label for="role">注册身份 <span style="color:  red;">*</span></label>
                <select id="role" name="role" required>
                    <option value="">-- 请选择 --</option>
                    <option value="student">学生</option>
                    <option value="teacher">教师</option>
                </select>
            </div>

            <div class="form-group">
                <button type="submit">注册</button>
            </div>
        </form>

        <div class="login-link">
            已有账户？<a href="${pageContext.request.contextPath}/index.jsp">点击登录</a>
        </div>
</div>
</body>
</html>
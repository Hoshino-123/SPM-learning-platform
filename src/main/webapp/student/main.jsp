<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>学生中心</title>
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
    <div class="welcome">
        <h1>欢迎来到学生中心！</h1>
        <p>在这里你可以浏览课程资料、观看视频、查看作业并提交作业。</p>
    </div>

    <div class="menu-grid">
        <div class="menu-card">
            <a href="${pageContext.request.contextPath}/material?action=list&type=document">
                <h3>📄 课程资料</h3>
                <p>下载和查看教师发布的课程资料</p>
            </a>
        </div>

        <div class="menu-card">
            <a href="${pageContext.request.contextPath}/material?action=list&type=video">
                <h3>🎥 教学视频</h3>
                <p>观看教师发布的教学视频</p>
            </a>
        </div>

        <div class="menu-card">
            <a href="${pageContext.request.contextPath}/homework?action=list">
                <h3>📝 我的作业</h3>
                <p>查看作业并提交</p>
            </a>
        </div>
    </div>
</div>
</body>
</html>
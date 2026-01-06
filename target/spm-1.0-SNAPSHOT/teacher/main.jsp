<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>教师中心</title>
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
        <h1>欢迎来到教师中心！</h1>
        <p>在这里你可以发布课程资料、上传教学视频、发布作业并批改学生提交的作业。</p>
    </div>

    <div class="menu-grid">
        <div class="menu-card">
            <a href="${pageContext.request.contextPath}/teacher/material_upload.jsp">
                <h3>📄 发布资料</h3>
                <p>上传课程资料（文档或视频）</p>
            </a>
        </div>

        <div class="menu-card">
            <a href="${pageContext.request.contextPath}/material?action=teacher_list">
                <h3>📋 管理资料</h3>
                <p>查看、编辑和删除已发布的资料</p>
            </a>
        </div>

        <!-- ⭐ 新增：查看评论 -->
        <div class="menu-card">
            <a href="${pageContext. request.contextPath}/comment?action=teacher_list">
                <h3>💬 学生评论</h3>
                <p>查看学生对你的资料的评论</p>
            </a>
        </div>

        <div class="menu-card">
            <a href="${pageContext. request.contextPath}/teacher/homework_publish.jsp">
                <h3>📝 发布作业</h3>
                <p>发布新的课程作业</p>
            </a>
        </div>

        <div class="menu-card">
            <a href="${pageContext.request.contextPath}/homework?action=teacher_list">
                <h3>📊 管理作业</h3>
                <p>查看、编辑和删除已发布的作业</p>
            </a>
        </div>
    </div>


    </div>
</div>
</body>
</html>
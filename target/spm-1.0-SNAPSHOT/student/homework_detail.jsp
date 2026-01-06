<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>作业详情</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        .homework-info {
            background: white;
            padding: 30px;
            border-radius:  8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .homework-info h2 {
            color: #333;
            margin-bottom: 15px;
        }

        .homework-info p {
            color: #666;
            margin-bottom: 10px;
            line-height: 1.6;
        }

        .homework-info . meta {
            color: #999;
            font-size: 14px;
            margin-top: 15px;
            padding-top: 15px;
            border-top:  1px solid #eee;
        }

        .download-btn {
            display: inline-block;
            background: #28a745;
            color: white;
            padding: 10px 20px;
            border-radius: 4px;
            text-decoration: none;
            margin-top: 10px;
            transition: background 0.3s;
        }

        .download-btn:hover {
            background: #218838;
        }

        .submission-section {
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .submission-section h3 {
            color: #333;
            margin-bottom: 20px;
        }

        .submission-status {
            padding: 15px;
            background: #f0f8ff;
            border-left: 4px solid #007bff;
            border-radius: 4px;
            margin-bottom: 20px;
        }

        .submission-status.submitted {
            background: #d4edda;
            border-color: #28a745;
        }

        .submission-form {
            border-top: 1px solid #eee;
            padding-top:  20px;
        }

        .submission-info {
            padding: 15px;
            background: #f9f9f9;
            border-radius: 4px;
        }

        .submission-info p {
            margin-bottom: 10px;
        }

        .score {
            font-size: 18px;
            color: #28a745;
            font-weight: bold;
        }

        .edit-btn {
            display: inline-block;
            background: #ffc107;
            color: #333;
            padding: 8px 15px;
            border-radius: 4px;
            text-decoration: none;
            margin-top: 10px;
            transition: background 0.3s;
        }

        .edit-btn:hover {
            background:  #e0a800;
        }

        .error {
            color: #dc3545;
            margin-bottom: 15px;
            padding: 10px;
            background: #f8d7da;
            border:  1px solid #f5c6cb;
            border-radius: 4px;
        }

        .submission-content {
            background: #f9f9f9;
            padding: 15px;
            border-radius: 4px;
            margin-top: 10px;
            white-space: pre-wrap;
            word-wrap: break-word;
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
        <h1>作业详情</h1>
        <a href="javascript:history.back()">← 返回上一页</a>
    </div>

    <div class="homework-info">
        <h2>${homework.title}</h2>
        <p>${homework.description}</p>
        <c:if test="${not empty homework.filePath}">
            <a class="download-btn" href="${pageContext.request.contextPath}/download?type=homework&id=${homework.id}">下载附件</a>
        </c:if>
        <div class="meta">
            <p>发布者: ${homework.teacherName}</p>
            <p>发布时间: ${homework.publishTime}</p>
        </div>
    </div>

    <div class="submission-section">
        <h3>📤 提交作业</h3>

        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <c:if test="${not empty submission}">
            <div class="submission-status submitted">
                <strong>✓ 已提交</strong>
            </div>
            <div class="submission-info">
                <p>提交时间: ${submission.submitTime}</p>

                <c:if test="${not empty submission.content}">
                    <p><strong>提交内容：</strong></p>
                    <div class="submission-content">${submission.content}</div>
                </c:if>

                <c:if test="${not empty submission.filePath}">
                    <p><a href="${pageContext.request.contextPath}/download?type=submission&id=${submission.id}">下载你的提交文件</a></p>
                </c:if>

                <c:if test="${not empty submission.score}">
                    <p>成绩: <span class="score">${submission.score}分</span></p>
                    <p>反馈: ${submission.feedback}</p>
                </c:if>
                <c:if test="${empty submission.score}">
                    <p>状态: 待批改</p>
                    <a class="edit-btn" href="${pageContext.request.contextPath}/submission?action=edit&id=${submission.id}">
                        ✏️ 修改提交
                    </a>
                </c:if>
            </div>
        </c:if>

        <c:if test="${empty submission}">
            <div class="submission-status">
                <strong>未提交</strong>
            </div>
            <form class="submission-form" method="post" action="${pageContext.request.contextPath}/submission?action=submit" enctype="multipart/form-data">
                <input type="hidden" name="homeworkId" value="${homework.id}">

                <div class="form-group">
                    <label for="content">作业内容（可选）</label>
                    <textarea id="content" name="content" placeholder="可以直接输入文字作业内容，或上传文件"></textarea>
                </div>

                <div class="form-group">
                    <label for="file">选择文件上传（可选）</label>
                    <input type="file" id="file" name="file" onchange="validateFile()">
                    <small style="color: #999;">文件大小不超过100MB</small>
                    <div id="fileSizeError" style="margin-top: 5px;"></div>
                </div>

                <div class="form-group">
                    <button type="submit">提交作业</button>
                </div>
            </form>
        </c:if>
    </div>
</div>
<script src="${pageContext.request.contextPath}/js/utils.js"></script>
<script>
    validateFileInput('file', 'fileSizeError', 'button[type="submit"]');
</script>
</body>
</html>
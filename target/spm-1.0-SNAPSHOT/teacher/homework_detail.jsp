<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<! DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>作业详情 - 教师端</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <style>
        .homework-info {
            background: white;
            padding: 20px;
            border-radius: 8px;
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

        .submissions-section {
            background: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }

        .submissions-section h3 {
            color: #333;
            margin-bottom: 15px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
        }

        table thead {
            background: #f8f9fa;
            border-bottom: 2px solid #ddd;
        }

        table th {
            padding: 15px;
            text-align:  left;
            font-weight: bold;
            color: #333;
        }

        table td {
            padding:  15px;
            border-bottom:  1px solid #eee;
        }

        table tr:hover {
            background: #f9f9f9;
        }

        .action-links {
            display: flex;
            gap: 10px;
        }

        .action-links a {
            padding: 6px 12px;
            border-radius: 4px;
            text-decoration: none;
            font-size: 14px;
            transition: background 0.3s;
            color: white;
        }

        .download-btn {
            background: #28a745;
        }

        .download-btn:hover {
            background: #218838;
        }

        .grade-btn {
            background: #007bff;
        }

        .grade-btn:hover {
            background: #0056b3;
        }

        .empty-message {
            text-align: center;
            padding: 30px;
            color: #999;
        }

        .status-badge {
            display: inline-block;
            padding: 4px 12px;
            border-radius:  20px;
            font-size:  12px;
            font-weight: bold;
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
        <h1>📝 作业详情</h1>
        <a href="${pageContext.request.contextPath}/homework?action=teacher_list">← 返回作业列表</a>
    </div>

    <div class="homework-info">
        <h2>${homework.title}</h2>
        <p>${homework.description}</p>
        <p style="color: #999; font-size: 14px; margin-top: 15px;">
            发布时间: ${homework.publishTime}
        </p>
        <c:if test="${not empty homework.filePath}">
            <p>
                <a href="${pageContext.request.contextPath}/download?type=homework&id=${homework.id}" style="color: #667eea; text-decoration: none;">
                    📎 下载作业附件
                </a>
            </p>
        </c:if>
    </div>

    <div class="submissions-section">
        <h3>📊 学生提交情况（共 ${not empty submissions ? submissions.size() : 0} 个）</h3>

        <c:if test="${empty submissions}">
            <div class="empty-message">
                <p>暂无学生提交</p>
            </div>
        </c:if>

        <c:if test="${not empty submissions}">
            <table>
                <thead>
                <tr>
                    <th>学生</th>
                    <th>提交时间</th>
                    <th>状态</th>
                    <th>成绩</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="submission" items="${submissions}">
                    <tr>
                        <td>${submission.studentName}</td>
                        <td>${submission.submitTime}</td>
                        <td>
                                    <span class="status-badge ${not empty submission.score ? 'status-graded' : 'status-submitted'}">
                                            ${not empty submission.score ? '✅ 已批改' : '📤 已提交'}
                                    </span>
                        </td>
                        <td>
                            <c:if test="${not empty submission.score}">
                                <strong>${submission.score} / 100</strong>
                            </c:if>
                            <c:if test="${empty submission.score}">
                                -
                            </c:if>
                        </td>
                        <td>
                            <div class="action-links">
                                <c:if test="${not empty submission. filePath}">
                                    <a class="download-btn" href="${pageContext.request.contextPath}/download?type=submission&id=${submission.id}">
                                        ⬇️ 下载
                                    </a>
                                </c:if>
                                <!-- ⭐ 修改：添加批改按钮，跳转到批改页面 -->
                                <a class="grade-btn" href="${pageContext.request.contextPath}/submission?action=grade&id=${submission.id}">
                                    ✏️ 批改
                                </a>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:if>
    </div>
</div>
</body>
</html>
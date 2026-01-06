package com.servlet.spm.controller;

import com.servlet.spm.dao.SubmissionDao;
import com.servlet.spm.model.HomeworkSubmission;
import com.servlet.spm.model.User;
import com.servlet.spm.util.FileUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta. servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/submission")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 104857600,
        maxRequestSize = 104857600
)
public class SubmissionServlet extends HttpServlet {
    private SubmissionDao submissionDao = new SubmissionDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req. setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String action = req.getParameter("action");
        User user = (User) req.getSession().getAttribute("user");

        try {
            if ("grade".equals(action)) {
                int submissionId = Integer.parseInt(req.getParameter("id"));
                HomeworkSubmission submission = submissionDao.findById(submissionId);

                System.out.println("✅ 加载批改页面，提交ID：" + submissionId);

                req.setAttribute("submission", submission);
                req.getRequestDispatcher("/teacher/grade_submission.jsp").forward(req, resp);

            } else if ("edit".equals(action)) {
                int submissionId = Integer.parseInt(req.getParameter("id"));
                HomeworkSubmission submission = submissionDao.findById(submissionId);

                if (submission != null && submission.getStudentId() == user.getId()) {
                    if (submission.getScore() != null && submission.getScore() > -1) {
                        System.out.println("❌ 作业已被批改，不能修改");
                        resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "作业已被批改，不能修改");
                        return;
                    }

                    System.out.println("✅ 加载修改页面，提交ID：" + submissionId);
                    req.setAttribute("submission", submission);
                    req.getRequestDispatcher("/student/edit_submission.jsp").forward(req, resp);
                } else {
                    resp.sendError(HttpServletResponse.SC_FORBIDDEN, "无权限访问");
                }
            }
        } catch (Exception e) {
            System.out.println("❌ SubmissionServlet GET 错误：");
            e.printStackTrace();
            try {
                resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "操作失败：" + e.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String action = req.getParameter("action");
        User user = (User) req.getSession().getAttribute("user");

        try {
            if ("submit".equals(action)) {
                System.out.println("\n📤 ========== 学生提交作业 ==========");
                int homeworkId = Integer.parseInt(req.getParameter("homeworkId"));
                String content = req.getParameter("content");

                HomeworkSubmission existing = submissionDao.findByHomeworkAndStudent(homeworkId, user.getId());
                if (existing != null) {
                    System.out.println("❌ 学生已提交过该作业");
                    req.setAttribute("homework_id", homeworkId);
                    req.setAttribute("error", "❌ 你已提交过该作业，不能重复提交");
                    req.getRequestDispatcher("/student/homework_detail.jsp").forward(req, resp);
                    return;
                }

                String fileName = null;
                Part filePart = null;

                try {
                    filePart = req.getPart("file");
                } catch (Exception e) {
                    System.out.println("❌ 文件大小超出限制或其他上传错误：" + e.getMessage());
                    req.setAttribute("error", "❌ 文件大小超出限制（最大 100MB）或上传失败，请重试");
                    resp.sendRedirect(req.getContextPath() + "/homework?action=detail&id=" + homeworkId);
                    return;
                }

                if (filePart != null && filePart.getSize() > 0) {
                    long fileSize = filePart.getSize();
                    long maxSize = 100 * 1024 * 1024;

                    if (fileSize > maxSize) {
                        System. out.println("❌ 文件过大：" + (fileSize / 1024 / 1024) + "MB，超过限制");
                        req. setAttribute("error", "❌ 文件过大（" + (fileSize / 1024 / 1024) + "MB），最大限制 100MB");
                        resp. sendRedirect(req.getContextPath() + "/homework?action=detail&id=" + homeworkId);
                        return;
                    }

                    String originalFileName = filePart.getSubmittedFileName();
                    System.out.println("原始文件名：" + originalFileName);
                    System.out.println("文件大小：" + (fileSize / 1024 / 1024) + "MB");

                    fileName = FileUtil.generateFileName(originalFileName);
                    String uploadPath = FileUtil.getUploadPath();
                    File uploadDir = new File(uploadPath);
                    if (!uploadDir.exists()) {
                        uploadDir.mkdirs();
                    }

                    File file = new File(uploadPath, fileName);
                    filePart.write(file. getAbsolutePath());
                    System.out.println("✅ 文件保存成功：" + file.getAbsolutePath());
                }

                HomeworkSubmission submission = new HomeworkSubmission();
                submission.setHomeworkId(homeworkId);
                submission.setStudentId(user.getId());
                if (fileName != null) {
                    submission.setFilePath(FileUtil.getRelativePath(fileName));
                }
                submission.setContent(content);
                submission.setSubmitTime(LocalDateTime.now());

                submissionDao.add(submission);
                System.out.println("✅ 作业提交记录插入数据库");
                System.out.println("========== 提交完成 ==========\n");

                resp.sendRedirect(req.getContextPath() + "/homework?action=detail&id=" + homeworkId);

            } else if ("update".equals(action)) {
                System.out.println("\n📝 ========== 学生修改提交 ==========");
                int submissionId = Integer. parseInt(req.getParameter("submissionId"));
                String content = req.getParameter("content");

                HomeworkSubmission submission = submissionDao.findById(submissionId);
                if (submission != null && submission.getStudentId() == user.getId()) {
                    if (submission.getScore() != null && submission.getScore() > -1) {
                        System.out.println("❌ 作业已被批改，不能修改");
                        req.setAttribute("error", "❌ 作业已被批改，不能修改");
                        resp.sendRedirect(req.getContextPath() + "/homework?action=detail&id=" + submission.getHomeworkId());
                        return;
                    }

                    String fileName = null;
                    Part filePart = null;

                    try {
                        filePart = req.getPart("file");
                    } catch (Exception e) {
                        System. out.println("❌ 文件大小超出限制：" + e.getMessage());
                        req.setAttribute("error", "❌ 文件大小超出限制（最大 100MB）");
                        resp.sendRedirect(req.getContextPath() + "/homework?action=detail&id=" + submission.getHomeworkId());
                        return;
                    }

                    if (filePart != null && filePart.getSize() > 0) {
                        long fileSize = filePart.getSize();
                        long maxSize = 100 * 1024 * 1024;

                        if (fileSize > maxSize) {
                            System.out.println("❌ 文件过大：" + (fileSize / 1024 / 1024) + "MB");
                            req.setAttribute("error", "❌ 文件过大（" + (fileSize / 1024 / 1024) + "MB），最大限制 100MB");
                            resp.sendRedirect(req.getContextPath() + "/homework?action=detail&id=" + submission.getHomeworkId());
                            return;
                        }

                        if (submission.getFilePath() != null && ! submission.getFilePath().isEmpty()) {
                            String uploadPath = FileUtil.getUploadPath();
                            String oldFileName = submission.getFilePath().replace("\\", "/");
                            oldFileName = oldFileName.substring(oldFileName.lastIndexOf("/") + 1);
                            File oldFile = new File(uploadPath, oldFileName);
                            if (oldFile.exists() && oldFile.isFile()) {
                                boolean deleted = oldFile.delete();
                                System.out.println((deleted ? "✅" : "❌") + " 旧文件删除");
                            }
                        }

                        String originalFileName = filePart.getSubmittedFileName();
                        System.out.println("新文件名：" + originalFileName);
                        System.out. println("新文件大小：" + (fileSize / 1024 / 1024) + "MB");

                        fileName = FileUtil.generateFileName(originalFileName);
                        String uploadPath = FileUtil.getUploadPath();
                        File uploadDir = new File(uploadPath);
                        if (!uploadDir.exists()) {
                            uploadDir.mkdirs();
                        }

                        File file = new File(uploadPath, fileName);
                        filePart.write(file.getAbsolutePath());
                        System.out. println("✅ 新文件保存成功：" + file.getAbsolutePath());

                        submission.setFilePath(FileUtil.getRelativePath(fileName));
                    }

                    submission.setContent(content);
                    submission.setSubmitTime(LocalDateTime.now());
                    submissionDao.update(submission);

                    System.out.println("✅ 提交修改成功，ID：" + submissionId);
                    System.out.println("========== 修改完成 ==========\n");
                }

                resp.sendRedirect(req.getContextPath() + "/homework?action=detail&id=" + submission. getHomeworkId());

            } else if ("grade".equals(action)) {
                System.out.println("\n📝 ========== 教师批改作业 ==========");
                int submissionId = Integer.parseInt(req.getParameter("submissionId"));
                int score = Integer.parseInt(req. getParameter("score"));
                String feedback = req.getParameter("feedback");

                System.out.println("提交ID：" + submissionId + "，成绩：" + score);

                submissionDao.gradeSubmission(submissionId, score, feedback);

                HomeworkSubmission submission = submissionDao.findById(submissionId);
                System.out.println("✅ 作业批改成功");
                System.out.println("========== 批改完成 ==========\n");

                resp.sendRedirect(req.getContextPath() + "/homework?action=teacher_detail&id=" + submission.getHomeworkId());
            }
        } catch (Exception e) {
            System.out.println("❌ SubmissionServlet POST 错误：");
            e.printStackTrace();
            try {
                resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "操作失败：" + e.getMessage());
            } catch (Exception ex) {
                ex. printStackTrace();
            }
        }
    }
}
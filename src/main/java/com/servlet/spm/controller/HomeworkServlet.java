package com.servlet.spm.controller;

import com.servlet.spm.dao.HomeworkDao;
import com.servlet.spm.dao.SubmissionDao;
import com.servlet.spm.model.Homework;
import com.servlet.spm.model.HomeworkSubmission;
import com.servlet.spm.model.User;
import com.servlet.spm.util.FileUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/homework")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 104857600,
        maxRequestSize = 104857600
)
public class HomeworkServlet extends HttpServlet {
    private HomeworkDao homeworkDao = new HomeworkDao();
    private SubmissionDao submissionDao = new SubmissionDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String action = req.getParameter("action");
        User user = (User) req.getSession().getAttribute("user");

        try {
            if ("list".equals(action)) {
                List<Homework> homeworks = homeworkDao.findAll();
                System.out.println("✅ 加载作业列表，数量：" + homeworks.size());
                req.setAttribute("homeworks", homeworks);
                req.getRequestDispatcher("/student/homework_list.jsp").forward(req, resp);
            } else if ("teacher_list".equals(action)) {
                List<Homework> homeworks = homeworkDao.findByTeacherId(user.getId());
                System.out.println("✅ 加载教师作业列表，教师ID：" + user.getId() + "，数量：" + homeworks.size());
                req.setAttribute("homeworks", homeworks);
                req.getRequestDispatcher("/teacher/homework_list.jsp").forward(req, resp);
            } else if ("detail".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Homework homework = homeworkDao. findById(id);
                HomeworkSubmission submission = null;
                if ("student".equals(user.getRole())) {
                    submission = submissionDao.findByHomeworkAndStudent(id, user.getId());
                }
                System.out.println("✅ 加载作业详情，ID：" + id);
                req.setAttribute("homework", homework);
                req.setAttribute("submission", submission);
                req.getRequestDispatcher("/student/homework_detail.jsp").forward(req, resp);
            } else if ("teacher_detail".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Homework homework = homeworkDao.findById(id);
                List<HomeworkSubmission> submissions = submissionDao.findByHomeworkId(id);
                System.out.println("✅ 加载教师作业详情，ID：" + id + "，提交数：" + submissions.size());
                req.setAttribute("homework", homework);
                req.setAttribute("submissions", submissions);
                req.getRequestDispatcher("/teacher/homework_detail.jsp").forward(req, resp);
            } else if ("edit".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Homework homework = homeworkDao. findById(id);
                req.setAttribute("homework", homework);
                req.getRequestDispatcher("/teacher/homework_edit.jsp").forward(req, resp);
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Homework homework = homeworkDao.findById(id);
                if (homework != null && homework.getTeacherId() == user.getId()) {
                    if (homework.getFilePath() != null && !homework. getFilePath().isEmpty()) {
                        String uploadPath = FileUtil.getUploadPath();
                        String filePath = homework.getFilePath().replace("\\", "/");
                        String fileName = filePath.substring(filePath.lastIndexOf("/") + 1);
                        File file = new File(uploadPath, fileName);
                        if (file. exists() && file.isFile()) {
                            boolean deleted = file.delete();
                            System. out.println((deleted ? "✅" : "❌") + " 文件删除：" + file.getAbsolutePath());
                        }
                    }
                    homeworkDao. delete(id);
                    System.out.println("✅ 作业删除成功，ID：" + id);
                }
                resp.sendRedirect(req.getContextPath() + "/homework?action=teacher_list");
            }
        } catch (Exception e) {
            System.out.println("❌ HomeworkServlet GET 错误：");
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
            if ("publish".equals(action)) {
                System.out.println("\n📤 ========== 开始发布作业 ==========");
                String title = req. getParameter("title");
                String description = req.getParameter("description");
                String fileName = null;

                System.out.println("标题：" + title);
                System. out.println("用户ID：" + user.getId());

                Part filePart = null;
                try {
                    filePart = req.getPart("file");
                } catch (Exception e) {
                    System. out.println("❌ 文件大小超出限制或其他上传错误：" + e.getMessage());
                    // ⭐ 修改：不跳转，直接在原页面显示错误
                    req.setAttribute("error", "❌ 文件大小超出限制（最大 100MB）或上传失败，请重试");
                    req.getRequestDispatcher("/teacher/homework_publish.jsp").forward(req, resp);
                    return;
                }

                if (filePart != null && filePart.getSize() > 0) {
                    long fileSize = filePart.getSize();
                    long maxSize = 100 * 1024 * 1024;

                    if (fileSize > maxSize) {
                        System.out.println("❌ 文件过大：" + (fileSize / 1024 / 1024) + "MB，超过限制");
                        // ⭐ 修改：不跳转，直接在原页面显示错误
                        req.setAttribute("error", "❌ 作业文件过大（" + (fileSize / 1024 / 1024) + "MB），最大限制 100MB");
                        req.getRequestDispatcher("/teacher/homework_publish.jsp").forward(req, resp);
                        return;
                    }

                    String originalFileName = filePart.getSubmittedFileName();
                    System.out.println("原始文件名：" + originalFileName);
                    System.out.println("文件大小：" + (fileSize / 1024 / 1024) + "MB");

                    fileName = FileUtil.generateFileName(originalFileName);
                    String uploadPath = FileUtil.getUploadPath();
                    File uploadDir = new File(uploadPath);
                    if (!uploadDir. exists()) {
                        uploadDir.mkdirs();
                    }

                    File file = new File(uploadPath, fileName);
                    filePart.write(file.getAbsolutePath());
                    System.out.println("✅ 文件保存成功：" + file. getAbsolutePath());
                }

                Homework homework = new Homework();
                homework.setTitle(title);
                homework.setDescription(description);
                if (fileName != null) {
                    homework.setFilePath(FileUtil.getRelativePath(fileName));
                }
                homework. setTeacherId(user.getId());
                homework.setPublishTime(LocalDateTime.now());

                int id = homeworkDao.add(homework);
                System.out.println("✅ 作业记录插入数据库，ID：" + id);
                System.out.println("========== 发布完成 ==========\n");

                req.setAttribute("message", "✅ 作业发布成功！");
                req. getRequestDispatcher("/teacher/homework_publish.jsp").forward(req, resp);

            } else if ("update".equals(action)) {
                System.out.println("\n📝 ========== 开始更新作业 ==========");
                int id = Integer.parseInt(req.getParameter("id"));
                String title = req.getParameter("title");
                String description = req. getParameter("description");

                Homework homework = homeworkDao.findById(id);
                if (homework != null && homework.getTeacherId() == user.getId()) {
                    homework.setTitle(title);
                    homework. setDescription(description);
                    homeworkDao.update(homework);
                    req.setAttribute("message", "✅ 作业更新成功！");
                    System.out.println("✅ 作业更新成功，ID：" + id);
                    System.out.println("========== 更新完成 ==========\n");
                }
                req.setAttribute("homework", homework);
                req.getRequestDispatcher("/teacher/homework_edit.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            System.out.println("❌ HomeworkServlet POST 错误：");
            e.printStackTrace();
            // ⭐ 修改：不跳转到错误页面，直接在原页面显示错误
            req.setAttribute("error", "❌ 操作失败：" + e. getMessage());
            try {
                if ("publish".equals(req.getParameter("action"))) {
                    req.getRequestDispatcher("/teacher/homework_publish.jsp").forward(req, resp);
                } else if ("update". equals(req.getParameter("action"))) {
                    req. getRequestDispatcher("/teacher/homework_edit.jsp").forward(req, resp);
                }
            } catch (Exception ex) {
                System.out.println("转发到页面时发生异常：");
                ex.printStackTrace();
                try {
                    resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "操作失败");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}
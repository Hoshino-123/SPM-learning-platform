package com.servlet.spm.controller;

import com.servlet.spm.dao.MaterialDao;
import com.servlet.spm.dao.CommentDao;
import com.servlet.spm.model.Material;
import com.servlet.spm.model.Comment;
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

@WebServlet("/material")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 104857600,
        maxRequestSize = 104857600
)
public class MaterialServlet extends HttpServlet {
    private MaterialDao materialDao = new MaterialDao();
    private CommentDao commentDao = new CommentDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String action = req.getParameter("action");

        try {
            if ("list".equals(action)) {
                String type = req.getParameter("type");
                List<Material> materials;
                if (type != null && !type.isEmpty()) {
                    materials = materialDao.findByType(type);
                    System.out.println("✅ 加载" + (type.equals("video") ? "视频" : "文档") + "列表，数量：" + materials.size());
                } else {
                    materials = materialDao.findAll();
                    System.out.println("✅ 加载所有资料列表，数量：" + materials.size());
                }
                req.setAttribute("materials", materials);
                req.setAttribute("type", type);
                req.getRequestDispatcher("/student/materials_list.jsp").forward(req, resp);

            } else if ("detail".equals(action)) {
                int id = Integer.parseInt(req. getParameter("id"));
                Material material = materialDao.findById(id);
                List<Comment> comments = commentDao. findByMaterialId(id);

                System.out.println("✅ 加载资料详情，ID：" + id + "，评论数：" + comments.size());

                req.setAttribute("material", material);
                req.setAttribute("comments", comments);
                req.setAttribute("type", req.getParameter("type"));
                req.getRequestDispatcher("/student/material_detail.jsp").forward(req, resp);

            } else if ("teacher_list".equals(action)) {
                User user = (User) req.getSession().getAttribute("user");
                if (user == null) {
                    resp.sendRedirect(req.getContextPath() + "/index.jsp");
                    return;
                }
                List<Material> materials = materialDao.findByUploaderId(user.getId());
                System.out.println("✅ 加载教师资料列表，教师ID：" + user.getId() + "，数量：" + materials.size());
                req. setAttribute("materials", materials);
                req.getRequestDispatcher("/teacher/materials_list.jsp").forward(req, resp);

            } else if ("edit".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Material material = materialDao.findById(id);
                req.setAttribute("material", material);
                req.getRequestDispatcher("/teacher/material_edit.jsp").forward(req, resp);

            } else if ("delete".equals(action)) {
                User user = (User) req.getSession().getAttribute("user");
                int id = Integer.parseInt(req. getParameter("id"));
                Material material = materialDao.findById(id);

                if (material != null && material.getUploaderId() == user.getId()) {
                    String uploadPath = FileUtil.getUploadPath();
                    String fileName = material.getFilePath().replace("\\", "/");
                    fileName = fileName.substring(fileName.lastIndexOf("/") + 1);
                    File file = new File(uploadPath, fileName);
                    if (file.exists() && file.isFile()) {
                        boolean deleted = file.delete();
                        System.out.println((deleted ? "✅" : "❌") + " 文件删除：" + file.getAbsolutePath());
                    }
                    materialDao.delete(id);
                    System.out.println("✅ 资料删除成功，ID：" + id);
                }
                resp.sendRedirect(req.getContextPath() + "/material?action=teacher_list");
            }
        } catch (Exception e) {
            System.out.println("❌ MaterialServlet GET 错误：");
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
            if ("upload".equals(action)) {
                System.out.println("\n📤 ========== 开始上传资料 ==========");
                String title = req.getParameter("title");
                String description = req.getParameter("description");
                String fileType = req.getParameter("fileType");

                System.out.println("标题：" + title);
                System.out.println("类型：" + fileType);
                System.out.println("用户ID：" + user.getId());

                Part filePart = null;
                try {
                    filePart = req.getPart("file");
                } catch (Exception e) {
                    System.out.println("❌ 文件大小超出限制或其他上传错误：" + e. getMessage());
                    req.setAttribute("error", "❌ 文件大小超出限制（最大 100MB）或上传失败，请重试");
                    req.getRequestDispatcher("/teacher/material_upload.jsp").forward(req, resp);
                    return;
                }

                if (filePart == null || filePart.getSize() == 0) {
                    System. out.println("❌ 文件为空");
                    req.setAttribute("error", "请选择要上传的文件");
                    req.getRequestDispatcher("/teacher/material_upload.jsp").forward(req, resp);
                    return;
                }

                long fileSize = filePart.getSize();
                long maxSize = 100 * 1024 * 1024;

                if (fileSize > maxSize) {
                    System.out.println("❌ 文件过大：" + (fileSize / 1024 / 1024) + "MB，超过限制");
                    req.setAttribute("error", "❌ 文件过大（" + (fileSize / 1024 / 1024) + "MB），最大限制 100MB");
                    req.getRequestDispatcher("/teacher/material_upload.jsp").forward(req, resp);
                    return;
                }

                String originalFileName = filePart.getSubmittedFileName();
                System.out.println("原始文件名：" + originalFileName);
                System.out.println("文件大小：" + (fileSize / 1024 / 1024) + "MB");

                String fileName = FileUtil.generateFileName(originalFileName);
                String uploadPath = FileUtil.getUploadPath();
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                File file = new File(uploadPath, fileName);
                filePart.write(file. getAbsolutePath());
                System.out.println("✅ 文件保存成功：" + file.getAbsolutePath());

                Material material = new Material();
                material.setTitle(title);
                material.setDescription(description);
                material.setFilePath(FileUtil.getRelativePath(fileName));
                material.setFileType(fileType);
                material. setUploaderId(user.getId());
                material.setUploadTime(LocalDateTime.now());

                int id = materialDao.add(material);
                System.out.println("✅ 资料记录插入数据库，ID：" + id);
                System.out.println("========== 上传完成 ==========\n");

                req.setAttribute("message", "✅ 资料上传成功！");
                req.getRequestDispatcher("/teacher/material_upload.jsp").forward(req, resp);

            } else if ("update".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String title = req.getParameter("title");
                String description = req. getParameter("description");

                Material material = materialDao.findById(id);
                if (material != null && material.getUploaderId() == user.getId()) {
                    material.setTitle(title);
                    material.setDescription(description);
                    materialDao.update(material);
                    req.setAttribute("message", "✅ 资料更新成功！");
                    System.out.println("✅ 资料更新成功，ID：" + id);
                }
                req.setAttribute("material", material);
                req.getRequestDispatcher("/teacher/material_edit.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            System.out.println("❌ MaterialServlet POST 错误：");
            e.printStackTrace();

            req. setAttribute("error", "❌ 上传失败：" + e.getMessage());
            try {
                req.getRequestDispatcher("/teacher/material_upload.jsp").forward(req, resp);
            } catch (Exception ex) {
                System.out.println("转发到页面时发生异常：");
                ex.printStackTrace();
                try {
                    resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "上传失败");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}
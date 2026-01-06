package com.servlet.spm.controller;

import com.servlet.spm.dao.CommentDao;
import com.servlet.spm.dao.MaterialDao;
import com.servlet.spm.model.Comment;
import com.servlet.spm.model.Material;
import com.servlet.spm.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/comment")
public class CommentServlet extends HttpServlet {
    private CommentDao commentDao = new CommentDao();
    private MaterialDao materialDao = new MaterialDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String action = req.getParameter("action");
        User user = (User) req.getSession().getAttribute("user");

        try {
            if ("list".equals(action)) {
                int materialId = Integer.parseInt(req.getParameter("id"));
                Material material = materialDao.findById(materialId);
                List<Comment> comments = commentDao. findByMaterialId(materialId);

                System.out.println("✅ 加载评论列表，资料ID：" + materialId + "，评论数：" + comments.size());

                req.setAttribute("material", material);
                req.setAttribute("comments", comments);
                req.getRequestDispatcher("/student/comments_list.jsp").forward(req, resp);

            } else if ("teacher_list".equals(action)) {
                List<Material> materials = materialDao.findByUploaderId(user.getId());
                List<Comment> allComments = new ArrayList<>();

                for (Material material : materials) {
                    List<Comment> comments = commentDao.findByMaterialId(material.getId());
                    allComments.addAll(comments);
                }

                System. out.println("✅ 教师查看评论列表，教师ID：" + user.getId() + "，总评论数：" + allComments.size());

                req.setAttribute("materials", materials);
                req. setAttribute("comments", allComments);
                req.getRequestDispatcher("/teacher/comments_list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            System.out.println("❌ CommentServlet GET 错误：");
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
        String action = req. getParameter("action");
        User user = (User) req.getSession().getAttribute("user");

        try {
            if ("add".equals(action)) {
                int materialId = Integer.parseInt(req.getParameter("materialId"));
                String content = req.getParameter("content");

                if (content == null || content.trim().isEmpty()) {
                    System.out.println("❌ 评论内容为空");
                    resp.sendRedirect(req.getContextPath() + "/comment?action=list&id=" + materialId);
                    return;
                }

                Comment comment = new Comment();
                comment.setMaterialId(materialId);
                comment.setUserId(user.getId());
                comment.setContent(content);
                comment.setCommentTime(LocalDateTime.now());

                int id = commentDao.add(comment);
                System.out.println("✅ 评论添加成功，ID：" + id + "，资料ID：" + materialId);

                resp.sendRedirect(req.getContextPath() + "/comment?action=list&id=" + materialId);
            }
        } catch (Exception e) {
            System.out.println("❌ CommentServlet POST 错误：");
            e.printStackTrace();
            try {
                resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "操作失败：" + e.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
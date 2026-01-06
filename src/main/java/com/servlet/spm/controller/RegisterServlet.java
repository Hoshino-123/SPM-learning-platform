package com.servlet.spm.controller;

import com.servlet.spm.dao.UserDao;
import jakarta.servlet. ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        req.getRequestDispatcher("/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String confirmPassword = req.getParameter("confirmPassword");
            String role = req.getParameter("role");

            // 验证输入
            if (username == null || username.trim().isEmpty()) {
                req.setAttribute("error", "用户名不能为空");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                return;
            }

            if (password == null || password.trim().isEmpty()) {
                req.setAttribute("error", "密码不能为空");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                return;
            }

            if (password.length() < 6) {
                req.setAttribute("error", "密码长度必须至少6位");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                return;
            }

            if (!password.equals(confirmPassword)) {
                req. setAttribute("error", "两次输入的密码不一致");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                return;
            }

            if (userDao.usernameExists(username)) {
                req.setAttribute("error", "用户名已被注册");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                return;
            }

            boolean success = userDao.register(username, password, role);
            if (success) {
                System.out.println("✅ 用户注册成功：" + username + "，角色：" + role);
                req.setAttribute("message", "✅ 注册成功！请登录");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
            } else {
                req.setAttribute("error", "注册失败，请稍后重试");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            System. out.println("❌ RegisterServlet 错误：");
            e.printStackTrace();
            req.setAttribute("error", "注册失败：" + e. getMessage());
            try {
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
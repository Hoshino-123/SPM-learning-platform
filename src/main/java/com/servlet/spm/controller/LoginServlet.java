package com.servlet.spm.controller;

import com.servlet.spm.dao.UserDao;
import com.servlet.spm.model.User;
import com.servlet.spm.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String role = req.getParameter("role");

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            req.setAttribute("error", "用户名或密码不能为空");
            req.getRequestDispatcher("index.jsp").forward(req, resp);
            return;
        }

        User user = userDao.findByUsernameAndRole(username, role);

        if (user != null && PasswordUtil.verifyPassword(password, user.getPassword())) {
            req.getSession().setAttribute("user", user);

            if ("student".equals(role)) {
                resp. sendRedirect(req.getContextPath() + "/student/main.jsp");
            } else if ("teacher".equals(role)) {
                resp.sendRedirect(req.getContextPath() + "/teacher/main.jsp");
            } else if ("admin".equals(role)) {
                resp. sendRedirect(req.getContextPath() + "/admin/main.jsp");
            }
            return;
        }

        req.setAttribute("error", "用户名、密码或角色错误");
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}
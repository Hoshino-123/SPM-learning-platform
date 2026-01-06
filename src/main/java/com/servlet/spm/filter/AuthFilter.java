package com.servlet.spm.filter;

import com.servlet.spm.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter(filterName = "AuthFilter",
        urlPatterns = {
        "/student/*",
        "/teacher/*",
        "/homework",
        "/material",
        "/comment",
        "/download"
        })

public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig config) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        User user = null;
        if (session != null) {
            user = (User) session.getAttribute("user");
        }


        if (user == null) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/index.jsp");
            return;
        }

        String path = httpRequest.getRequestURI();
        String role = user.getRole();

        if (path.contains("/student") && !role.equals("student")) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "无权限访问");
            return;
        }

        if (path.contains("/teacher") && !role.equals("teacher")) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "无权限访问");
            return;
        }

        chain. doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
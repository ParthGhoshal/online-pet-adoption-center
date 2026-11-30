package com.pawsconnect.filter;

import com.pawsconnect.model.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/** Checks login for protected pages and admin role for /admin/* pages. */
@WebFilter(urlPatterns = {"/admin/*", "/apply", "/myApplications"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // admin pages are only for admin
        if (request.getServletPath().startsWith("/admin") && !user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/pets");
            return;
        }

        chain.doFilter(req, res);
    }
}

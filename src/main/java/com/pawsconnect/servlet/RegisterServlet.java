package com.pawsconnect.servlet;

import com.pawsconnect.dao.UserDAO;
import com.pawsconnect.model.User;
import com.pawsconnect.util.PassUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // basic validation
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()
                || password == null || password.length() < 4) {
            request.setAttribute("error", "Fill all fields (password must be at least 4 characters)");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        try {
            User user = new User(name.trim(), email.trim(), PassUtil.hash(password), "USER");
            if (userDAO.register(user)) {
                response.sendRedirect(request.getContextPath() + "/login");
            } else {
                request.setAttribute("error", "This email is already registered");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("Database error during register", e);
        }
    }
}

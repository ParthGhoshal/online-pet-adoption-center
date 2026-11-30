package com.pawsconnect.servlet;

import com.pawsconnect.dao.ApplicationDAO;
import com.pawsconnect.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/** Application tracking page for the user (Pending / Approved / Rejected). */
@WebServlet("/myApplications")
public class MyApplicationsServlet extends HttpServlet {

    private ApplicationDAO appDAO = new ApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        try {
            request.setAttribute("applications", appDAO.getByUser(user.getId()));
            request.getRequestDispatcher("/myApplications.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Could not load applications", e);
        }
    }
}

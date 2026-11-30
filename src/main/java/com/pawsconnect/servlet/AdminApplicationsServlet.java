package com.pawsconnect.servlet;

import com.pawsconnect.dao.ApplicationDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/** Admin sees all applications and can approve / reject them. */
@WebServlet("/admin/applications")
public class AdminApplicationsServlet extends HttpServlet {

    private ApplicationDAO appDAO = new ApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("applications", appDAO.getAll());
            request.getRequestDispatcher("/admin/applications.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Could not load applications", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String status = request.getParameter("status");
        // only allow these two values
        if (!"Approved".equals(status) && !"Rejected".equals(status)) {
            response.sendRedirect(request.getContextPath() + "/admin/applications");
            return;
        }
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            appDAO.updateStatus(id, status);
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException("Could not update application", e);
        }
        response.sendRedirect(request.getContextPath() + "/admin/applications");
    }
}

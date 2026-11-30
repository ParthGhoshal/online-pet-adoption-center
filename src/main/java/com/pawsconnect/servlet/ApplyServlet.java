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

/** A logged in user applies to adopt a pet. */
@WebServlet("/apply")
public class ApplyServlet extends HttpServlet {

    private ApplicationDAO appDAO = new ApplicationDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        String message = request.getParameter("message");

        try {
            int petId = Integer.parseInt(request.getParameter("petId"));

            if (!appDAO.hasApplied(user.getId(), petId)) {
                appDAO.add(user.getId(), petId, message);
            }
            response.sendRedirect(request.getContextPath() + "/myApplications");
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException("Could not submit application", e);
        }
    }
}

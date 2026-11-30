package com.pawsconnect.servlet;

import com.pawsconnect.dao.PetDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/** Admin only (checked by AuthFilter). */
@WebServlet("/admin/deletePet")
public class DeletePetServlet extends HttpServlet {

    private PetDAO petDAO = new PetDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            petDAO.deletePet(id);
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException("Could not delete pet", e);
        }
        response.sendRedirect(request.getContextPath() + "/pets");
    }
}

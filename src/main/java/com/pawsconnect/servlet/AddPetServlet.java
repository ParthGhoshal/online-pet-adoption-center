package com.pawsconnect.servlet;

import com.pawsconnect.dao.PetDAO;
import com.pawsconnect.model.Pet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/** Admin only (checked by AuthFilter). */
@WebServlet("/admin/addPet")
public class AddPetServlet extends HttpServlet {

    private PetDAO petDAO = new PetDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/admin/addPet.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String type = request.getParameter("type");
        String breed = request.getParameter("breed");
        String gender = request.getParameter("gender");
        String description = request.getParameter("description");

        int age;
        try {
            age = Integer.parseInt(request.getParameter("age"));
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Age must be a number");
            request.getRequestDispatcher("/admin/addPet.jsp").forward(request, response);
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            request.setAttribute("error", "Pet name is required");
            request.getRequestDispatcher("/admin/addPet.jsp").forward(request, response);
            return;
        }

        try {
            petDAO.addPet(new Pet(name.trim(), type, breed, age, gender, description));
            response.sendRedirect(request.getContextPath() + "/pets");
        } catch (SQLException e) {
            throw new ServletException("Could not add pet", e);
        }
    }
}

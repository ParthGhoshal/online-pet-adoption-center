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
import java.util.List;

/** Shows all pets. Also handles the search filters (keyword, type, gender, max age). */
@WebServlet("/pets")
public class PetListServlet extends HttpServlet {

    private PetDAO petDAO = new PetDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        String type = request.getParameter("type");
        String gender = request.getParameter("gender");

        int maxAge = 0;
        try {
            String ageText = request.getParameter("maxAge");
            if (ageText != null && !ageText.isEmpty()) {
                maxAge = Integer.parseInt(ageText);
            }
        } catch (NumberFormatException e) {
            maxAge = 0; // ignore wrong input
        }

        try {
            List<Pet> pets = petDAO.search(keyword, type, gender, maxAge);
            request.setAttribute("pets", pets);
            request.getRequestDispatcher("/pets.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Could not load pets", e);
        }
    }
}

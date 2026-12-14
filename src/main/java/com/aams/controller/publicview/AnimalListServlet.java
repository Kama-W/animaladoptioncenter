package com.aams.controller.publicview;

import com.aams.service.AnimalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/animals")
public class AnimalListServlet extends HttpServlet {

    private final AnimalService animalService = new AnimalService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("animals", animalService.listForPublic());
            req.setAttribute("totalInCenter", animalService.totalInCenter());
            req.getRequestDispatcher("/WEB-INF/views/public/animal-list.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
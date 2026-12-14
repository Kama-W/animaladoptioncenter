package com.aams.controller.publicview;

import com.aams.model.Animal;
import com.aams.service.AnimalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private final AnimalService animalService = new AnimalService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("totalInCenter", animalService.totalInCenter());
            Animal featured = animalService.getFeaturedAnimal();
            req.setAttribute("featuredAnimal", featured);
            req.getRequestDispatcher("/WEB-INF/views/public/home.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
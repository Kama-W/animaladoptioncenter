package com.aams.controller.publicview;

import com.aams.model.Animal;
import com.aams.service.AnimalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/animals/detail")
public class AnimalDetailServlet extends HttpServlet {

    private final AnimalService animalService = new AnimalService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) { resp.sendError(400, "Missing id"); return; }
        try {
            Animal a = animalService.getById(Integer.parseInt(idStr));
            if (a == null) { resp.sendError(404); return; }
            req.setAttribute("animal", a);
            req.getRequestDispatcher("/WEB-INF/views/public/animal-detail.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendError(400, "Invalid id");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
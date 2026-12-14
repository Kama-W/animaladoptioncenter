package com.aams.controller.customer;

import com.aams.dao.CustomerDAO;
import com.aams.model.Animal;
import com.aams.model.Customer;
import com.aams.model.User;
import com.aams.service.AdoptionService;
import com.aams.service.AnimalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {"/customer/apply", "/customer/apply/submit"})
public class ApplicationSubmitServlet extends HttpServlet {

    private final AdoptionService adoptionService = new AdoptionService();
    private final AnimalService animalService = new AnimalService();
    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int animalId = Integer.parseInt(req.getParameter("animalId"));
            Animal animal = animalService.getById(animalId);
            if (animal == null) { resp.sendError(404); return; }
            req.setAttribute("animal", animal);
            req.getRequestDispatcher("/WEB-INF/views/customer/apply-adoption.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendError(400, "Invalid animal id");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        try {
            Customer customer = customerDAO.findByUserId(user.getUserId());
            int animalId = Integer.parseInt(req.getParameter("animalId"));
            String message = req.getParameter("message");

            adoptionService.submit(customer.getCustomerId(), animalId, message);
            resp.sendRedirect(req.getContextPath() + "/customer/applications");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            try {
                req.setAttribute("animal", animalService.getById(
                        Integer.parseInt(req.getParameter("animalId"))));
            } catch (Exception ignored) { }
            req.getRequestDispatcher("/WEB-INF/views/customer/apply-adoption.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
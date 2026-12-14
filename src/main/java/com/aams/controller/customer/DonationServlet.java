package com.aams.controller.customer;

import com.aams.dao.CustomerDAO;
import com.aams.model.Animal;
import com.aams.model.Customer;
import com.aams.model.User;
import com.aams.model.enums.Role;
import com.aams.service.AnimalService;
import com.aams.service.DonationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/donations")
public class DonationServlet extends HttpServlet {

    private final DonationService donationService = new DonationService();
    private final AnimalService animalService = new AnimalService();
    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            List<Animal> animals = animalService.listForDonation();
            req.setAttribute("animals", animals);

            String animalIdParam = req.getParameter("animalId");
            if (animalIdParam != null && !animalIdParam.isEmpty()) {
                req.setAttribute("selectedAnimalId", animalIdParam);
            }
            req.getRequestDispatcher("/WEB-INF/views/public/donate.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null || user.getRole() != Role.CUSTOMER) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        try {
            Customer customer = customerDAO.findByUserId(user.getUserId());

            String animalIdParam = req.getParameter("animalId");
            Integer animalId = (animalIdParam == null || animalIdParam.isEmpty())
                    ? null : Integer.parseInt(animalIdParam);

            donationService.donate(customer.getCustomerId(), animalId,
                    req.getParameter("amount"), req.getParameter("message"));

            req.getSession().setAttribute("flash", "Thank you! Your donation was received.");
            resp.sendRedirect(req.getContextPath() + "/customer/donations");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            try { req.setAttribute("animals", animalService.listForDonation()); }
            catch (Exception ignored) { }
            req.getRequestDispatcher("/WEB-INF/views/public/donate.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
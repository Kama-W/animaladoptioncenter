package com.aams.controller.customer;

import com.aams.dao.CustomerDAO;
import com.aams.model.Customer;
import com.aams.model.User;
import com.aams.service.AdoptionService;
import com.aams.service.AnimalService;
import com.aams.service.DonationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/customer/dashboard")
public class CustomerDashboardServlet extends HttpServlet {

    private final AnimalService animalService = new AnimalService();
    private final AdoptionService adoptionService = new AdoptionService();
    private final DonationService donationService = new DonationService();
    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        try {
            Customer customer = customerDAO.findByUserId(user.getUserId());

            req.setAttribute("totalInCenter",  animalService.totalInCenter());
            req.setAttribute("myApplications",
                    adoptionService.listForCustomer(customer.getCustomerId()).size());
            req.setAttribute("myDonationsTotal",
                    donationService.totalForCustomer(customer.getCustomerId()));
            req.getRequestDispatcher("/WEB-INF/views/customer/dashboard.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
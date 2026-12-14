package com.aams.controller.customer;

import com.aams.dao.CustomerDAO;
import com.aams.model.Customer;
import com.aams.model.User;
import com.aams.service.DonationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/customer/donations")
public class CustomerDonationsServlet extends HttpServlet {

    private final DonationService donationService = new DonationService();
    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        try {
            Customer customer = customerDAO.findByUserId(user.getUserId());
            req.setAttribute("donations",
                    donationService.listForCustomer(customer.getCustomerId()));
            req.setAttribute("totalDonated",
                    donationService.totalForCustomer(customer.getCustomerId()));
            req.getRequestDispatcher("/WEB-INF/views/customer/donation-history.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
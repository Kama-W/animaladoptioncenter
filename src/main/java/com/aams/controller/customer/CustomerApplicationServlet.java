package com.aams.controller.customer;

import com.aams.dao.CustomerDAO;
import com.aams.model.Customer;
import com.aams.model.User;
import com.aams.service.AdoptionService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/customer/applications")
public class CustomerApplicationServlet extends HttpServlet {

    private final AdoptionService adoptionService = new AdoptionService();
    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        try {
            Customer customer = customerDAO.findByUserId(user.getUserId());
            req.setAttribute("applications",
                    adoptionService.listForCustomer(customer.getCustomerId()));
            req.getRequestDispatcher("/WEB-INF/views/customer/my-applications.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
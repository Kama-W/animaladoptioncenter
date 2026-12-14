package com.aams.controller.admin;

import com.aams.service.DonationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/donations")
public class AdminDonationServlet extends HttpServlet {

    private final DonationService donationService = new DonationService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("donations", donationService.listAll());
            req.setAttribute("totalAll", donationService.totalAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/donation-report.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
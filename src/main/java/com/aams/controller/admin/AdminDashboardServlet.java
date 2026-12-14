package com.aams.controller.admin;

import com.aams.service.AdoptionService;
import com.aams.service.AnimalService;
import com.aams.service.DonationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private final AnimalService animalService = new AnimalService();
    private final AdoptionService adoptionService = new AdoptionService();
    private final DonationService donationService = new DonationService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("totalInCenter",      animalService.totalInCenter());
            req.setAttribute("adoptionsWeek",      adoptionService.adoptionsPastWeek());
            req.setAttribute("adoptionsMonth",     adoptionService.adoptionsPastMonth());
            req.setAttribute("appsApproved",       adoptionService.approvedCount());
            req.setAttribute("appsPending",        adoptionService.pendingCount());
            req.setAttribute("totalDonations",     donationService.totalAll());
            req.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
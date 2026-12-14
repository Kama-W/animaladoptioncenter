package com.aams.controller.admin;

import com.aams.dao.AdminDAO;
import com.aams.model.Admin;
import com.aams.model.User;
import com.aams.model.enums.ApplicationStatus;
import com.aams.service.AdoptionService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {
        "/admin/applications",
        "/admin/applications/approve",
        "/admin/applications/reject"
})
public class AdminApplicationServlet extends HttpServlet {

    private final AdoptionService adoptionService = new AdoptionService();
    private final AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String statusParam = req.getParameter("status");
        ApplicationStatus filter = null;
        if (statusParam != null && !statusParam.isEmpty()) {
            try { filter = ApplicationStatus.valueOf(statusParam.toUpperCase()); }
            catch (IllegalArgumentException ignored) { }
        }
        try {
            req.setAttribute("filter", filter);
            req.setAttribute("applications", adoptionService.listForStaff(filter));
            req.getRequestDispatcher("/WEB-INF/views/admin/review-applications.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        String path = req.getServletPath();
        String idParam = req.getParameter("applicationId");
        String notes = req.getParameter("notes");

        try {
            Admin admin = adminDAO.findByUserId(user.getUserId());
            int appId = Integer.parseInt(idParam);

            if ("/admin/applications/approve".equals(path)) {
                adoptionService.approve(appId, admin.getAdminId(), notes);
            } else if ("/admin/applications/reject".equals(path)) {
                adoptionService.reject(appId, admin.getAdminId(), notes);
            } else {
                resp.sendError(404); return;
            }
            resp.sendRedirect(req.getContextPath() + "/admin/applications");

        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            doGet(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
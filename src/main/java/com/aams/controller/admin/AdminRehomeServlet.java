package com.aams.controller.admin;

import com.aams.dao.AdminDAO;
import com.aams.model.Admin;
import com.aams.model.User;
import com.aams.model.enums.RequestStatus;
import com.aams.service.RehomeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {
        "/admin/rehome",
        "/admin/rehome/approve",
        "/admin/rehome/reject"
})
public class AdminRehomeServlet extends HttpServlet {

    private final RehomeService rehomeService = new RehomeService();
    private final AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String statusParam = req.getParameter("status");
        RequestStatus filter = null;
        if (statusParam != null && !statusParam.isEmpty()) {
            try { filter = RequestStatus.valueOf(statusParam.toUpperCase()); }
            catch (IllegalArgumentException ignored) { }
        }
        try {
            req.setAttribute("filter", filter);
            req.setAttribute("requests", rehomeService.listForStaff(filter));
            req.getRequestDispatcher("/WEB-INF/views/admin/review-rehome.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        String path = req.getServletPath();
        String idParam = req.getParameter("requestId");
        String notes = req.getParameter("notes");

        try {
            Admin admin = adminDAO.findByUserId(user.getUserId());
            int requestId = Integer.parseInt(idParam);

            if ("/admin/rehome/approve".equals(path)) {
                rehomeService.approve(requestId, admin.getAdminId(), notes);
            } else if ("/admin/rehome/reject".equals(path)) {
                rehomeService.reject(requestId, admin.getAdminId(), notes);
            } else {
                resp.sendError(404); return;
            }
            resp.sendRedirect(req.getContextPath() + "/admin/rehome");

        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            doGet(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
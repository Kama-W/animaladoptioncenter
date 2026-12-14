package com.aams.controller.customer;

import com.aams.dao.CustomerDAO;
import com.aams.model.Customer;
import com.aams.model.User;
import com.aams.service.RehomeService;
import com.aams.util.FileUploadUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {"/customer/rehome", "/customer/rehome/submit"})
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize        = 5L * 1024 * 1024,
        maxRequestSize     = 6L * 1024 * 1024
)
public class RehomeSubmitServlet extends HttpServlet {

    private final RehomeService rehomeService = new RehomeService();
    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/customer/submit-rehome.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        try {
            Customer customer = customerDAO.findByUserId(user.getUserId());
            Integer age = parseIntOrNull(req.getParameter("ageMonths"));

            Part imagePart = req.getPart("image");
            String imageUrl = FileUploadUtil.saveImage(imagePart, getServletContext());

            rehomeService.submit(customer.getCustomerId(),
                    req.getParameter("name"),
                    req.getParameter("species"),
                    req.getParameter("breed"),
                    req.getParameter("gender"),
                    age,
                    req.getParameter("color"),
                    req.getParameter("description"),
                    req.getParameter("reason"),
                    imageUrl);

            resp.sendRedirect(req.getContextPath() + "/customer/rehome/list");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/customer/submit-rehome.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private static Integer parseIntOrNull(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        try { return Integer.valueOf(s.trim()); } catch (NumberFormatException e) { return null; }
    }
}
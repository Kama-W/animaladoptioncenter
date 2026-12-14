package com.aams.controller.admin;

import com.aams.dao.AdminDAO;
import com.aams.model.Admin;
import com.aams.model.Animal;
import com.aams.model.User;
import com.aams.service.AnimalService;
import com.aams.util.FileUploadUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {
        "/admin/animals",
        "/admin/animals/form",
        "/admin/animals/save",
        "/admin/animals/archive"
})
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,   // 1 MB in memory
        maxFileSize        = 5L * 1024 * 1024,
        maxRequestSize     = 6L * 1024 * 1024
)
public class AdminAnimalServlet extends HttpServlet {

    private final AnimalService animalService = new AnimalService();
    private final AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();
        try {
            if ("/admin/animals".equals(path)) {
                req.setAttribute("animals", animalService.listForStaff());
                req.setAttribute("totalInCenter", animalService.totalInCenter());
                req.getRequestDispatcher("/WEB-INF/views/admin/manage-animals.jsp").forward(req, resp);
                return;
            }
            if ("/admin/animals/form".equals(path)) {
                String idStr = req.getParameter("id");
                if (idStr != null && !idStr.isEmpty()) {
                    Animal a = animalService.getById(Integer.parseInt(idStr));
                    if (a == null) { resp.sendError(404); return; }
                    req.setAttribute("animal", a);
                }
                req.getRequestDispatcher("/WEB-INF/views/admin/animal-form.jsp").forward(req, resp);
                return;
            }
            resp.sendError(404);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();
        User current = (User) req.getSession().getAttribute("currentUser");

        try {
            if ("/admin/animals/save".equals(path)) {
                String idStr = req.getParameter("animalId");
                Integer age = parseIntOrNull(req.getParameter("ageMonths"));

                // image upload
                Part imagePart = req.getPart("image");
                String existingUrl = req.getParameter("existingImageUrl");
                String imageUrl = FileUploadUtil.pick(imagePart, existingUrl, getServletContext());

                if (idStr == null || idStr.isEmpty()) {
                    Admin admin = adminDAO.findByUserId(current.getUserId());
                    Integer createdBy = admin == null ? null : admin.getAdminId();
                    animalService.create(
                            req.getParameter("name"),
                            req.getParameter("species"),
                            req.getParameter("breed"),
                            req.getParameter("gender"),
                            age,
                            req.getParameter("color"),
                            req.getParameter("description"),
                            req.getParameter("status"),
                            imageUrl,
                            createdBy);
                } else {
                    animalService.update(Integer.parseInt(idStr),
                            req.getParameter("name"),
                            req.getParameter("species"),
                            req.getParameter("breed"),
                            req.getParameter("gender"),
                            age,
                            req.getParameter("color"),
                            req.getParameter("description"),
                            req.getParameter("status"),
                            imageUrl);
                }
                resp.sendRedirect(req.getContextPath() + "/admin/animals");
                return;
            }

            if ("/admin/animals/archive".equals(path)) {
                animalService.archive(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/admin/animals");
                return;
            }
            resp.sendError(404);

        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/admin/animal-form.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private static Integer parseIntOrNull(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        try { return Integer.valueOf(s.trim()); } catch (NumberFormatException e) { return null; }
    }
}
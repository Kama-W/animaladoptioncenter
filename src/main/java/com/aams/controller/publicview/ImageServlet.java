package com.aams.controller.publicview;

import com.aams.util.FileUploadUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

@WebServlet("/images/*")
public class ImageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pathInfo = req.getPathInfo(); // e.g. "/abcd1234.jpg"
        if (pathInfo == null || pathInfo.length() < 2) {
            resp.sendError(404);
            return;
        }
        String filename = pathInfo.substring(1);

        // Basic safety: no slashes, no ..
        if (filename.contains("/") || filename.contains("\\") || filename.contains("..")) {
            resp.sendError(400);
            return;
        }

        File dir = FileUploadUtil.externalUploadDirectory();
        File file = new File(dir, filename);
        if (!file.exists()) {
            resp.sendError(404);
            return;
        }

        String contentType = getServletContext().getMimeType(filename);
        if (contentType == null) contentType = "application/octet-stream";
        resp.setContentType(contentType);
        resp.setContentLengthLong(file.length());
        Files.copy(file.toPath(), resp.getOutputStream());
    }
}
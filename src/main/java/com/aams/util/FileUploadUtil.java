package com.aams.util;

import javax.servlet.ServletContext;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class FileUploadUtil {

    private static final long MAX_BYTES = 5L * 1024 * 1024; // 5 MB
    private static final Set<String> ALLOWED_CONTENT_TYPES = new HashSet<>(Arrays.asList(
            "image/jpeg", "image/png", "image/webp", "image/gif"));
    private static final Set<String> ALLOWED_EXTENSIONS = new HashSet<>(Arrays.asList(
            "jpg", "jpeg", "png", "webp", "gif"));

    private FileUploadUtil() { }

    /**
     * Saves an uploaded image and returns its public URL path.
     * If the image was stored inside the webapp, returns "/uploads/<uuid>.<ext>".
     * If it was stored in the external fallback directory, returns
     * Returns null if no file was uploaded (empty part).
     * Throws IllegalArgumentException on validation failure.
     */
    public static String saveImage(Part part, ServletContext ctx) throws IOException {
        if (part == null || part.getSize() == 0) return null;
        if (part.getSize() > MAX_BYTES)
            throw new IllegalArgumentException("Image is larger than 5 MB.");

        String contentType = part.getContentType();
        if (contentType == null || !ALLOWED_CONTENT_TYPES.contains(contentType.toLowerCase()))
            throw new IllegalArgumentException("Unsupported image type. Use JPG, PNG, WEBP, or GIF.");

        String original = part.getSubmittedFileName();
        String ext = "";
        if (original != null && original.contains(".")) {
            ext = original.substring(original.lastIndexOf('.') + 1).toLowerCase();
        }
        if (!ALLOWED_EXTENSIONS.contains(ext))
            throw new IllegalArgumentException("Unsupported file extension: " + ext);

        // Try the webapp-relative uploads directory first.
        String webappPath = ctx.getRealPath("/uploads");
        File dir = null;
        String urlPrefix = "/uploads/";

        if (webappPath != null) {
            File candidate = new File(webappPath);
            if (candidate.exists() || candidate.mkdirs()) {
                dir = candidate;
            }
        }

        // Fallback: external directory outside the WAR.
        if (dir == null) {
            String externalPath = System.getProperty("user.home")
                    + File.separator + "animaladoptioncenter-uploads";
            File external = new File(externalPath);
            if (!external.exists() && !external.mkdirs())
                throw new IOException("Cannot create uploads directory at " + externalPath);
            dir = external;
            urlPrefix = "/images/"; // served by ImageServlet (add-on below)
        }

        String newName = UUID.randomUUID().toString().replace("-", "") + "." + ext;
        Path target = Paths.get(dir.getAbsolutePath(), newName);

        try (InputStream in = part.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }
        return urlPrefix + newName;
    }

    /** Returns the current image URL if a new file wasn't uploaded. */
    public static String pick(Part part, String existingUrl, ServletContext ctx) throws IOException {
        String saved = saveImage(part, ctx);
        return saved != null ? saved : existingUrl;
    }

    /** The external fallback directory. Used by ImageServlet. */
    public static File externalUploadDirectory() {
        return new File(System.getProperty("user.home")
                + File.separator + "animaladoptioncenter-uploads");
    }
}
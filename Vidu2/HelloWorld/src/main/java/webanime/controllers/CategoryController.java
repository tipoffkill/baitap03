package webanime.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import webanime.models.Category;
import webanime.service.CategoryService;
import webanime.service.CategoryServiceImpl;
import webanime.utils.Constant;

@WebServlet(urlPatterns = "/admin/category")
@MultipartConfig( fileSizeThreshold = 1024 * 1024, // 1MB
                  maxFileSize = Constant.MAX_FILE_SIZE,
                  maxRequestSize = Constant.MAX_REQUEST_SIZE )
public class CategoryController extends HttpServlet {
    private final CategoryService service = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                req.getRequestDispatcher("/views/admin/category-add.jsp").forward(req, resp);
                return;
            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("category", service.get(id));
                req.getRequestDispatcher("/views/admin/category-edit.jsp").forward(req, resp);
                return;
            case "delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                service.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/admin/category?action=list");
                return;
            default: // list
                req.setAttribute("cateList", service.getAll());
                req.getRequestDispatcher("/views/admin/category-list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            String name = req.getParameter("name");
            String iconPath = saveIcon(req, "iconFile"); // trả về đường dẫn /uploads/xxx.png hoặc null
            service.insert(new Category(0, name, iconPath));
            resp.sendRedirect(req.getContextPath() + "/admin/category?action=list");
            return;
        }

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");
            String oldIcon = req.getParameter("oldIcon"); // giữ nếu không upload mới
            String newIcon = saveIcon(req, "iconFile");
            String finalIcon = (newIcon != null) ? newIcon : oldIcon;
            service.edit(new Category(id, name, finalIcon));
            resp.sendRedirect(req.getContextPath() + "/admin/category?action=list");
        }
    }

    /** Lưu file ảnh vào thư mục /uploads trong webapp và trả về URL tương đối (/uploads/xxx) */
    private String saveIcon(HttpServletRequest req, String partName) throws IOException, ServletException {
        Part part = req.getPart(partName);
        if (part == null || part.getSize() == 0) return null;

        // Kiểm tra content-type cơ bản
        String ct = part.getContentType();
        if (ct == null || !ct.startsWith("image/")) return null;

        // Thư mục thực tế
        String realUploadPath = getServletContext().getRealPath(Constant.UPLOAD_DIR);
        if (realUploadPath == null) { // đề phòng container không có real path
            realUploadPath = getServletContext().getResource(Constant.UPLOAD_DIR).getPath();
        }
        Files.createDirectories(Paths.get(realUploadPath));

        // Tên file duy nhất
        String submitted = Paths.get(part.getSubmittedFileName()).getFileName().toString();
        String ext = "";
        int dot = submitted.lastIndexOf('.');
        if (dot >= 0) ext = submitted.substring(dot);
        String savedName = UUID.randomUUID().toString().replace("-", "") + ext;

        // Ghi file
        File file = new File(realUploadPath, savedName);
        try (InputStream in = part.getInputStream(); OutputStream out = new FileOutputStream(file)) {
            in.transferTo(out);
        }

        // Trả về đường dẫn để nhúng trong <img src>
        return Constant.UPLOAD_DIR + "/" + savedName; // ví dụ: /uploads/abc.png
    }
}

package webanime.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import webanime.service.UserService;
import webanime.service.UserServiceImpl;

@WebServlet(urlPatterns = "/reset")
public class ResetPasswordController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String token = req.getParameter("token");
        if (token == null || token.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.setAttribute("token", token);
        req.getRequestDispatcher("/views/reset.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String token = req.getParameter("token");
        String newPass = req.getParameter("password");

        UserService svc = new UserServiceImpl();
        boolean ok = svc.verifyAndReset(token, newPass);
        if (ok) {
            // thành công → về login
            resp.sendRedirect(req.getContextPath() + "/login");
        } else {
            req.setAttribute("alert", "Token không hợp lệ hoặc đã hết hạn!");
            req.setAttribute("token", token);
            req.getRequestDispatcher("/views/reset.jsp").forward(req, resp);
        }
    }
}

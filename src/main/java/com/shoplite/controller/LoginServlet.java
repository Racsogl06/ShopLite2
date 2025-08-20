
package com.shoplite.controller;

import com.shoplite.service.AuthService;
import com.shoplite.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Optional;

@WebServlet(urlPatterns = {"/login", "/logout"})
public class LoginServlet extends HttpServlet {
    private final AuthService auth = new AuthService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("/logout".equals(req.getServletPath())) {
            req.getSession().invalidate();
            resp.sendRedirect("login");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        Optional<User> u = auth.authenticate(user, pass);
        if (u.isPresent()) {
            HttpSession session = req.getSession(true);
            session.setAttribute("user", u.get().getUsername());
            session.setAttribute("role", u.get().getRole());
            resp.sendRedirect(req.getContextPath() + "/app/products");
        } else {
            req.setAttribute("error", "Usuario o contraseña inválidos");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}

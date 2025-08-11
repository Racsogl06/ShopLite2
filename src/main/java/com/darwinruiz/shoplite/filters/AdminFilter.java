package com.darwinruiz.shoplite.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Requisito: permitir /admin solo a usuarios con rol "ADMIN"; los demás ven 403.jsp.
 */
@WebFilter("/admin/*")
public class AdminFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse p = (HttpServletResponse) res;

        HttpSession session = r.getSession(false);
        if (session != null && "ADMIN".equals(session.getAttribute("role"))) {
            chain.doFilter(req, res);
        }else {
            r.getRequestDispatcher("/403.jsp").forward(req, res);
        }

        // Requisito: validar sesión existente y atributo "role" con valor "ADMIN".
        // Si no cumple, hacer forward a /403.jsp. Si cumple, continuar.
        //chain.doFilter(req, res); // comportamiento temporal: compila y deja pasar
    }
}

package com.darwinruiz.shoplite.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Requisito: bloquear todo lo no público si no existe una sesión con auth=true.
 */
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse p = (HttpServletResponse) res;

        String uri = r.getRequestURI();
        HttpSession session = r.getSession(false);
        boolean esPublica =
                uri.endsWith("/index.jsp") || uri.endsWith("/login.jsp") ||
                uri.contains("/auth/login") || uri.endsWith("/");


        if (esPublica) {
           chain.doFilter(req, res);
            return;
        }
        if (session != null && Boolean.TRUE.equals(session.getAttribute("auth"))) {
            chain.doFilter(req, res);
        } else {
            p.sendRedirect(r.getContextPath() + "/login.jsp");
        }
        // Requisito: si no hay sesión válida (atributo "auth" true), redirigir a login.jsp.
        //chain.doFilter(req, res); // comportamiento temporal: compila y deja pasar
    }
}
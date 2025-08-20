
package com.shoplite.controller;

import com.shoplite.service.ProductService;
import com.shoplite.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@WebServlet(urlPatterns = {
        "/app/products",
        "/app/products/new",
        "/app/products/edit",
        "/app/products/delete"
})
public class ProductServlet extends HttpServlet {
    private final ProductService service = new ProductService();
    private static final int PAGE_SIZE = 10;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        if ("/app/products".equals(path)) {
            int page = 0;
            try { page = Integer.parseInt(req.getParameter("page")); } catch (Exception ignored){}
            List<Product> products = service.findAll(page, PAGE_SIZE);
            long total = service.count();
            req.setAttribute("products", products);
            req.setAttribute("page", page);
            req.setAttribute("pages", (int)Math.ceil((double)total / PAGE_SIZE));
            req.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(req, resp);
        } else if ("/app/products/new".equals(path)) {
            req.getRequestDispatcher("/WEB-INF/views/product_form.jsp").forward(req, resp);
        } else if ("/app/products/edit".equals(path)) {
            Long id = Long.parseLong(req.getParameter("id"));
            Optional<Product> p = service.findById(id);
            if (p.isPresent()) {
                req.setAttribute("product", p.get());
                req.getRequestDispatcher("/WEB-INF/views/product_form.jsp").forward(req, resp);
            } else {
                resp.sendError(404);
            }
        } else if ("/app/products/delete".equals(path)) {
            Long id = Long.parseLong(req.getParameter("id"));
            service.delete(id);
            resp.sendRedirect(req.getContextPath() + "/app/products");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String description = req.getParameter("description");
        BigDecimal price = new BigDecimal(req.getParameter("price"));

        Product p = new Product();
        p.setName(name); p.setDescription(description); p.setPrice(price);
        if (id == null || id.isBlank()) {
            service.create(p);
        } else {
            p.setId(Long.parseLong(id));
            service.update(p);
        }
        resp.sendRedirect(req.getContextPath() + "/app/products");
    }
}

package com.ecommerce.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import com.ecommerce.dao.ProductDAO;
import com.ecommerce.model.Product;

@WebServlet("/category")
public class CategoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int catId = Integer.parseInt(request.getParameter("cat"));

        List<Product> list = ProductDAO.getProductsByCategory(catId);

        System.out.println("Category ID: " + catId);
        System.out.println("Products fetched: " + list.size());

        request.setAttribute("productList", list);

        request.getRequestDispatcher("products.jsp").forward(request, response);
    }
}
package com.example;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class CrudServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.getWriter().println("READ: Data fetched successfully");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        String name = req.getParameter("name");
        res.getWriter().println("CREATE: " + name + " added");
    }

    protected void doPut(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.getWriter().println("UPDATE: Data updated");
    }

    protected void doDelete(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.getWriter().println("DELETE: Data deleted");
    }
}

package com.example.contact;

import java.io.IOException;
import java.util.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ContactManagerServlet extends HttpServlet {
    @Override
    public void init() {
        if (getServletContext().getAttribute("contacts") == null) {
            List<Contact> contacts = new ArrayList<>();
            getServletContext().setAttribute("contacts", contacts);
            getServletContext().setAttribute("nextId", 1);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("viewContacts.jsp");
        rd.forward(request, response);
    }
}

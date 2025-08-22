package com.example.contact;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EditContactServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        List<Contact> contacts = (List<Contact>) getServletContext().getAttribute("contacts");

        for (Contact c : contacts) {
            if (c.getId() == id) {
                request.setAttribute("contact", c);
                request.getRequestDispatcher("editContact.jsp").forward(request, response);
                return;
            }
        }
        request.setAttribute("error", "Contact not found!");
        request.getRequestDispatcher("viewContacts.jsp").forward(request, response);
    }
}

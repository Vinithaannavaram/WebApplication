package com.example.contact;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UpdateContactServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        List<Contact> contacts = (List<Contact>) getServletContext().getAttribute("contacts");

        for (Contact c : contacts) {
            if (c.getId() == id) {
                c.setName(name);
                c.setPhone(phone);
                c.setEmail(email);
                request.setAttribute("message", "Contact updated successfully!");
                request.getRequestDispatcher("viewContacts.jsp").forward(request, response);
                return;
            }
        }
        request.setAttribute("error", "Contact not found!");
        request.getRequestDispatcher("viewContacts.jsp").forward(request, response);
    }
}

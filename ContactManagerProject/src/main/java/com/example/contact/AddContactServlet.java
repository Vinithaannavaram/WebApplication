package com.example.contact;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddContactServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        // Input validation
        if (name == null || name.trim().isEmpty() ||
            phone == null || phone.trim().isEmpty() ||
            email == null || email.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required!");
            request.getRequestDispatcher("addContact.jsp").forward(request, response);
            return;
        }

        // Get contacts list from context, or create it if not exists
        ServletContext context = getServletContext();
        List<Contact> contacts = (List<Contact>) context.getAttribute("contacts");
        if (contacts == null) {
            contacts = new ArrayList<>();
            context.setAttribute("contacts", contacts);
        }

        //  Get nextId, or initialize if not exists
        Integer nextId = (Integer) context.getAttribute("nextId");
        if (nextId == null) {
            nextId = 1;
        }

        //  Add the new contact
        Contact newContact = new Contact(nextId, name, phone, email);
        contacts.add(newContact);

        //  Increment nextId and store back
        context.setAttribute("nextId", nextId + 1);

        //  Success message
        request.setAttribute("message", "Contact added successfully!");
        request.getRequestDispatcher("viewContacts.jsp").forward(request, response);
    }
}

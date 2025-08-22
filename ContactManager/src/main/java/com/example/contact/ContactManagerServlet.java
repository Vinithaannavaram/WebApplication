package com.example.contact;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ContactManagerServlet extends HttpServlet {
    private List<Contact> contacts;

    @Override
    public void init() {
        contacts = new ArrayList<>();
        getServletContext().setAttribute("contacts", contacts);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("viewContacts.jsp").forward(request, response);
    }
}

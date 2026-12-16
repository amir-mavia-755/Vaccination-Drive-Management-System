package com.vaccination;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/patients")
public class PatientServlet extends HttpServlet {

    static String[] names = new String[100];
    static int[] ages = new int[100];
    static String[] phones = new String[100];
    static String[] vaccines = new String[100];
    static String[] dates = new String[100];
    static String[] times = new String[100];
    static boolean[] vaccinated = new boolean[100];

    static int count = 0;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Registered Patients</h2>");

        for (int i = 0; i < count; i++) {
            out.println("<p>ID: " + (i + 1)
                    + " | Name: " + names[i]
                    + " | Vaccine: " + vaccines[i]
                    + " | Status: "
                    + (vaccinated[i] ? "Completed" : "Pending")
                    + "</p>");
        }
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");

        if ("register".equals(action)) {

            if (count >= 100) {
                out.println("Patient limit reached!");
                return;
            }

            names[count] = request.getParameter("name");
            ages[count] = Integer.parseInt(request.getParameter("age"));
            phones[count] = request.getParameter("phone");

            count++;

            out.println("<h2>Registration Successful!</h2>");
        }

        else if ("book".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id")) - 1;

            if (id < 0 || id >= count) {
                out.println("Invalid Patient ID!");
                return;
            }

            if (vaccines[id] != null) {
                out.println("Slot already booked!");
                return;
            }

            vaccines[id] = request.getParameter("vaccine");
            dates[id] = request.getParameter("date");
            times[id] = request.getParameter("time");

            out.println("<h2>Slot Booked Successfully!</h2>");
        }

        else if ("complete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id")) - 1;

            if (id < 0 || id >= count || vaccines[id] == null) {
                out.println("Invalid booking!");
                return;
            }

            vaccinated[id] = true;

            out.println("<h2>Vaccination Verified Successfully!</h2>");
        }

        else if ("certificate".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id")) - 1;

            if (id < 0 || id >= count ||
                vaccines[id] == null || !vaccinated[id]) {

                out.println("<h2>Certificate Not Available!</h2>");
                return;
            }

            out.println("<h1>VACCINATION CERTIFICATE</h1>");
            out.println("<hr>");
            out.println("<h3>Patient Name: " + names[id] + "</h3>");
            out.println("<p>Age: " + ages[id] + "</p>");
            out.println("<p>Phone: " + phones[id] + "</p>");
            out.println("<p>Vaccine: " + vaccines[id] + "</p>");
            out.println("<p>Date: " + dates[id] + "</p>");
            out.println("<p>Time: " + times[id] + "</p>");
            out.println("<h3>Status: Vaccination Completed</h3>");
            out.println("<p>DEMO CERTIFICATE - NOT AN OFFICIAL DOCUMENT</p>");
            out.println("<button onclick='window.print()'>Print Certificate</button>");
        }

        else {
            out.println("Invalid action!");
        }

        out.println("<br><a href='index.html'>Go Home</a>");
    }
}
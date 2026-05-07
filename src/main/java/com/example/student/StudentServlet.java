package com.example.student;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation that receives student details from index.html
 * and renders a profile card in table format.
 */
public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handles GET requests by delegating to {@link #doPost(HttpServletRequest, HttpServletResponse)}.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    /**
     * Handles POST request, validates input fields, and generates
     * an HTML response with student details.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Read all form parameters
        String name = safeTrim(request.getParameter("name"));
        String rollNumber = safeTrim(request.getParameter("rollNumber"));
        String branch = safeTrim(request.getParameter("branch"));
        String semester = safeTrim(request.getParameter("semester"));

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head><meta charset='UTF-8'><title>Student Profile Card</title></head>");
        out.println("<body>");
        out.println("<h2>Student Profile Card</h2>");

        // Basic validation: check if any field is empty
        if (name.isEmpty() || rollNumber.isEmpty() || branch.isEmpty() || semester.isEmpty()) {
            out.println("<p style='color: red;'>All fields are required. Please go back and fill the form.</p>");
            out.println("</body></html>");
            return;
        }

        // Render student details in table format
        out.println("<table style='border: 1px solid black; border-collapse: collapse;'>");
        out.println("<tr>");
        out.println("<th style='border: 1px solid black; padding: 8px;'>Field Name</th>");
        out.println("<th style='border: 1px solid black; padding: 8px;'>Value</th>");
        out.println("</tr>");

        out.println("<tr><td style='border: 1px solid black; padding: 8px;'>Name</td><td style='border: 1px solid black; padding: 8px;'>" + escapeHtml(name) + "</td></tr>");
        out.println("<tr><td style='border: 1px solid black; padding: 8px;'>Roll Number</td><td style='border: 1px solid black; padding: 8px;'>" + escapeHtml(rollNumber) + "</td></tr>");
        out.println("<tr><td style='border: 1px solid black; padding: 8px;'>Branch</td><td style='border: 1px solid black; padding: 8px;'>" + escapeHtml(branch) + "</td></tr>");
        out.println("<tr><td style='border: 1px solid black; padding: 8px;'>Semester</td><td style='border: 1px solid black; padding: 8px;'>" + escapeHtml(semester) + "</td></tr>");

        out.println("</table>");
        out.println("<p>Profile submitted successfully!</p>");
        out.println("</body>");
        out.println("</html>");
    }

    /**
     * Returns a trimmed string, or empty string if null.
     */
    private String safeTrim(String value) {
        return value == null ? "" : value.trim();
    }

    /**
     * Escapes basic HTML characters to prevent HTML injection.
     */
    private String escapeHtml(String input) {
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}

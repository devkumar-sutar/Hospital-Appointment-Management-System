package org.hospital.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminDashboard")
public class AdminDashboardController
extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        // GET SESSION
        HttpSession session =
                request.getSession(false);

        // SESSION CHECK
        if(session == null
        || session.getAttribute("userId") == null){

            response.sendRedirect("Login.html");
            return;
        }

        // ROLE CHECK
        String role =
        (String)session.getAttribute("role");

        if(!role.equals("admin")){

            response.sendRedirect("Login.html");
            return;
        }

        // FETCH DATA
        int userId =
        (Integer)session.getAttribute("userId");

        String name =
        (String)session.getAttribute("name");

        String email =
        (String)session.getAttribute("email");

        // HTML UI
        out.println("<html>");

        out.println("<head>");

        out.println("<title>Admin Dashboard</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<style>");

        out.println("body{margin:0;font-family:Arial;background:#f4f6f9;}");

        out.println(".sidebar{width:250px;height:100vh;background:rgba(11,61,145,0.75);position:fixed;padding-top:20px;}");

        out.println(".sidebar a{display:block;color:white;padding:15px;text-decoration:none;font-size:18px;}");

        out.println(".sidebar a:hover{background:#084298;}");

        out.println(".content{margin-left:260px;padding:30px;}");

        out.println(".card{border-radius:15px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        // SIDEBAR
        out.println("<div class='sidebar'>");

        out.println("<h3 class='text-white text-center mb-4'>Admin Panel</h3>");

        out.println("<a href='#'>Dashboard</a>");

        out.println("<a href='addDoctor'>Add Doctors</a>");
        
        out.println("<a href='viewDoctors'>View Doctors</a>");
        
        
        out.println("<a href='ManagePatient'>Manage Patients</a>");

        out.println("<a href='manageAppointments'>Appointments</a>");

        out.println("<a href='#'>Reports</a>");

        out.println("<a href='logout'>Logout</a>");

        out.println("</div>");

        // CONTENT
        out.println("<div class='content'>");

        out.println("<h2>Welcome Admin : "
                + name + "</h2>");

        out.println("<div class='card shadow p-4 mt-4'>");

        out.println("<h4 class='mb-3'>Admin Information</h4>");

        out.println("<p><b>Admin ID :</b> "
                + userId + "</p>");

        out.println("<p><b>Full Name :</b> "
                + name + "</p>");

        out.println("<p><b>Email :</b> "
                + email + "</p>");

        out.println("<p><b>Role :</b> "
                + role + "</p>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }
}
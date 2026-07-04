package org.hospital.controller;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.hospital.model.ManagePatientModel;

import org.hospital.services.ManagePatientService;
import org.hospital.services.ManagePatientServiceImpl;

@WebServlet("/ManagePatient")

public class ManagePatientController
extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)

            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        HttpSession session =
                request.getSession(false);

        if(session == null){

            response.sendRedirect("Login.html");

            return;
        }

        ManagePatientService service =
                new ManagePatientServiceImpl();

        List<ManagePatientModel> list =
                service.getAllPatients();

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Manage Patients</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body style='background:#f4f6f9;'>");

        out.println("<div class='container mt-5'>");

        out.println("<h1 style='text-align:center;' class='mb-4'>Manage Patients</h1>");
        out.println(

        		"<form method='get' action='ManagePatient' class='mb-4'>"

        		+

        		"<div class='row'>"

        		+

        		"<div class='col-md-10'>"

        		+

        		"<input type='text' name='search' class='form-control' placeholder='Search Patient by Id or Name'>"

        		+

        		"</div>"

        		+

        		"<div class='col-md-2'>"

        		+

        		"<button class='btn btn-primary w-100'>Search</button>"

        		+

        		"</div>"

        		+

        		"</div>"

        		+

        		"</form>"

        		);

        out.println("<table class='table table-bordered table-hover bg-white'>");

        out.println("<tr class='table-dark'>");

        out.println("<th>Patient ID</th>");
        out.println("<th>Patient Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Phone</th>");
        out.println("<th>Action</th>");

        out.println("</tr>");

        for(ManagePatientModel a : list){

            out.println("<tr>");

            out.println("<td>"
                    + a.getUser_id()
                    + "</td>");

            out.println("<td>"
                    + a.getFull_name()
                    + "</td>");

            out.println("<td>"
                    + a.getPatient_email()
                    + "</td>");

            out.println("<td>"
                    + a.getContact()
                    + "</td>");

            out.println("<td>");

            out.println(

            "<a href='DeletePatient?patientId="
            + a.getUser_id()

            + "' class='btn btn-danger btn-sm' "

            +

            "onclick='return confirm(\"Delete Patient?\")'>Delete</a>"

            );

            out.println("</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)

            throws ServletException, IOException {

        doGet(request, response);
    }
}
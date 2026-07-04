package org.hospital.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.hospital.model.AppointmentModel;
import org.hospital.services.AppointmentService;
import org.hospital.services.AppointmentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/viewAppointmentStatus")
public class ViewAppointmentStatusController
extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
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

        int patientId =
        (Integer)session.getAttribute("userId");

        AppointmentService service =
                new AppointmentServiceImpl();

        List<AppointmentModel> list =
        service.getAppointmentsByPatient(patientId);

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Appointment Status</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body style='background:#f4f6f9;'>");

        out.println("<div class='container mt-5'>");

        out.println("<h2 class='text-center mb-4'>My Appointments</h2>");

        out.println("<table class='table table-bordered table-hover bg-white'>");

        out.println("<tr class='table-dark'>");

        out.println("<th>ID</th>");
        out.println("<th>Doctor</th>");
        out.println("<th>Specialization</th>");
        out.println("<th>Date</th>");
        out.println("<th>Symptoms</th>");
        out.println("<th>Status</th>");
        out.println("<th>Action</th>");

        out.println("</tr>");

        for(AppointmentModel a : list){

            out.println("<tr>");

            out.println("<td>"
            + a.getAppointmentId()
            + "</td>");

            out.println("<td>"
            + a.getDoctorName()
            + "</td>");

            out.println("<td>"
            + a.getSpecialization()
            + "</td>");

            out.println("<td>"
            + a.getAppointmentDate()
            + "</td>");

            out.println("<td>"
            + a.getSymptoms()
            + "</td>");

            // STATUS
            if(a.getStatus() == 0){

                out.println(

                "<td class='text-warning fw-bold'>Pending</td>"

                );

            } else if(a.getStatus() == 1){

                out.println(

                "<td class='text-success fw-bold'>Accepted</td>"

                );

            } else {

                out.println(

                "<td class='text-danger fw-bold'>Rejected</td>"

                );
            }

            
         // CANCEL BUTTON

            out.println("<td>");

            if(a.getStatus() == 0){

                out.println(

                "<a href='cancelAppointment?appointmentId="
                + a.getAppointmentId()

                + "' class='btn btn-danger btn-sm' "

                +

                "onclick='return confirm(\"Cancel Appointment?\")'>Cancel</a>"

                );

            } else {

                out.println("-");

            }

            out.println("</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }
}
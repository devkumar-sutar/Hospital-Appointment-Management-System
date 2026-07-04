package org.hospital.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.hospital.model.AppointmentModel;
import org.hospital.services.AppointmentService;
import org.hospital.services.AppointmentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/bookAppointment")
public class BookAppointmentController
extends HttpServlet {

    // SHOW FORM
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

        String doctorId =
                request.getParameter("doctorId");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Book Appointment</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body style='background:#f4f6f9;'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='row justify-content-center'>");

        out.println("<div class='col-md-6'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header bg-primary text-white'>");

        out.println("<h3>Book Appointment</h3>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<form action='bookAppointment' method='post'>");

        out.println("<input type='hidden' name='doctorId' value='"
        + doctorId + "'>");

        out.println("<label>Appointment Date</label>");

        out.println("<input type='date' class='form-control mb-3' name='appointmentDate' required>");

        out.println("<label>Symptoms</label>");

        out.println("<textarea class='form-control mb-3' name='symptoms' required></textarea>");

        out.println("<button class='btn btn-primary w-100'>Book Appointment</button>");

        out.println("</form>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    // SAVE APPOINTMENT
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        int patientId =
        (Integer)session.getAttribute("userId");

        int doctorId =
        Integer.parseInt(
        request.getParameter("doctorId"));

        String appointmentDate =
                request.getParameter(
                "appointmentDate");

        String symptoms =
                request.getParameter(
                "symptoms");

        AppointmentModel model =
                new AppointmentModel();

        model.setPatientId(patientId);

        model.setDoctorId(doctorId);

        model.setAppointmentDate(
                appointmentDate);

        model.setSymptoms(symptoms);

        model.setStatus(0);

        AppointmentService service =
                new AppointmentServiceImpl();

        boolean b =
                service.isBookAppointment(model);

        if(b){


        	response.sendRedirect("viewDoctors?success=1");

           

        } else {

            response.getWriter().println(

            "<h2 style='color:red;text-align:center;margin-top:50px;'>Appointment Failed</h2>"

            );
        }
    }
}
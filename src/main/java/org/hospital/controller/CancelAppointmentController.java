package org.hospital.controller;

import java.io.IOException;

import org.hospital.services.AppointmentService;
import org.hospital.services.AppointmentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cancelAppointment")
public class CancelAppointmentController
extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if(session == null){

            response.sendRedirect("Login.html");
            return;
        }

        int patientId =
        (Integer)session.getAttribute("userId");

        int appointmentId =

        Integer.parseInt(
        request.getParameter("appointmentId"));

        AppointmentService service =
                new AppointmentServiceImpl();

        boolean b =
        service.cancelAppointment(
                appointmentId,
                patientId);

        response.sendRedirect(
        "viewAppointmentStatus");
    }
}
package org.hospital.controller;

import java.io.IOException;

import org.hospital.services.AppointmentService;
import org.hospital.services.AppointmentServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateAppointmentStatus")
public class UpdateAppointmentStatusController
extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int appointmentId =

        Integer.parseInt(
        request.getParameter("appointmentId"));

        int status =

        Integer.parseInt(
        request.getParameter("status"));

        AppointmentService service =
                new AppointmentServiceImpl();

        boolean b =
        service.updateAppointmentStatus(
                appointmentId,
                status);

        response.sendRedirect(
        "manageAppointments");
    }
}
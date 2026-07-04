package org.hospital.controller;

import java.io.IOException;

import org.hospital.repository.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/deleteDoctor")
public class DeleteDoctorController
extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // SESSION CHECK
        HttpSession session =
                request.getSession(false);

        if(session == null){

            response.sendRedirect("Login.html");
            return;
        }

        try {

            int doctorId =

            Integer.parseInt(
            request.getParameter("doctorId"));

            DBConnection db =
                    new DBConnection();

         // DELETE APPOINTMENTS FIRST

            db.ps = db.con.prepareStatement(

            "delete from appointments where doctor_id=?"

            );

            db.ps.setInt(1, doctorId);

            db.ps.executeUpdate();


            // NOW DELETE DOCTOR

            db.ps = db.con.prepareStatement(

            "delete from doctors where doctor_id=?"

            );

            db.ps.setInt(1, doctorId);

            int value =
            db.ps.executeUpdate();

            if(value > 0){

                response.sendRedirect(
                "viewDoctors");

            } else {

                response.getWriter().println(

                "<h2>Doctor Not Deleted</h2>"

                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
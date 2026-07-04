package org.hospital.controller;

import java.io.IOException;

import org.hospital.repository.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        try {

            // DB Object
            DBConnection db =
                    new DBConnection();

            // SQL Query
            db.ps = db.con.prepareStatement(
            "select * from users where email=? and password=?");

            db.ps.setString(1, email);
            db.ps.setString(2, password);

            // Execute Query
            db.rs = db.ps.executeQuery();

            // LOGIN SUCCESS
            if (db.rs.next()) {

                // Fetch User Data
                int userId =
                        db.rs.getInt("user_id");

                String fullName =
                        db.rs.getString("full_name");

                String userEmail =
                        db.rs.getString("email");

                String role =
                        db.rs.getString("role");

                // Create Session
                HttpSession session =
                        request.getSession();

                session.setAttribute(
                        "userId", userId);

                session.setAttribute(
                        "name", fullName);

                session.setAttribute(
                        "email", userEmail);

                session.setAttribute(
                        "role", role);

                // ADMIN LOGIN
                if (role.equals("admin")) {

                    response.sendRedirect(
                    "adminDashboard");

                }

                // PATIENT LOGIN
                else {

                    response.sendRedirect(
                    "patientDashboardd");
                }

            }

            // INVALID LOGIN
            else {

                response.setContentType("text/html");

                response.getWriter().println(
                "<h2 style='color:red;text-align:center;margin-top:50px;'>Invalid Email or Password</h2>");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
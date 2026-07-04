package org.hospital.controller;

import java.io.IOException;


import java.io.PrintWriter;

import org.hospital.model.DoctorModel;
import org.hospital.services.DoctorService;
import org.hospital.services.DoctorServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addDoctor")
public class AddDoctorController
extends HttpServlet {

    // SHOW FORM
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        // SESSION CHECK
        HttpSession session =
                request.getSession(false);

        if(session == null){

            response.sendRedirect("Login.html");
            return;
        }

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Add Doctor</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body style='background:#f4f6f9;'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='row justify-content-center'>");

        out.println("<div class='col-md-6'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header text-white' style='background:rgba(11,61,145,0.75);'>");

        out.println("<h3>Add Doctor</h3>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<form action='addDoctor' method='post'>");

        out.println("<input class='form-control mb-3' name='doctorName' placeholder='Doctor Name' required>");

        out.println("<input class='form-control mb-3' name='specialization' placeholder='Specialization' required>");

        out.println("<input class='form-control mb-3' name='experience' placeholder='Experience' required>");

        out.println("<input class='form-control mb-3' name='fees' placeholder='Fees' required>");

        out.println("<input class='form-control mb-3' name='email' placeholder='Email' required>");

        out.println("<input class='form-control mb-3' name='phone' placeholder='Phone' required>");

        out.println("<button class='btn btn-primary w-100'  style='background:rgba(11,61,145,0.75);'>Add Doctor</button>");

        out.println("</form>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    // SAVE DATA
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String doctorName =
                request.getParameter("doctorName");

        String specialization =
                request.getParameter("specialization");

        String experience =
                request.getParameter("experience");

        double fees =
                Double.parseDouble(
                request.getParameter("fees"));

        String email =
                request.getParameter("email");

        String phone =
                request.getParameter("phone");

        DoctorModel model =
                new DoctorModel();

        model.setDoctorName(doctorName);

        model.setSpecialization(specialization);

        model.setExperience(experience);

        model.setFees(fees);

        model.setEmail(email);

        model.setPhone(phone);

        DoctorService service =
                new DoctorServiceImpl();

        boolean b =
                service.isAddDoctor(model);

        if(b){

        	 response.sendRedirect("viewDoctors");

        } else {

            response.getWriter().println(

            "<h2 style='color:red;text-align:center;margin-top:50px;'>Doctor Not Added</h2>"

            );
        }
    }
}
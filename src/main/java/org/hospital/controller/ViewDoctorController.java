package org.hospital.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.hospital.model.DoctorModel;
import org.hospital.services.DoctorService;
import org.hospital.services.DoctorServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/viewDoctors")
public class ViewDoctorController
extends HttpServlet {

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
        
        
        
        String role =
        		(String)session.getAttribute("role");
        

        if(session == null){

            response.sendRedirect("Login.html");
            return;
        }

        DoctorService service =
                new DoctorServiceImpl();

        //List<DoctorModel> list =
                //service.getAllDoctors();
        
        
        String search =
        		request.getParameter("search");

        		List<DoctorModel> list;

        		if(search != null
        		&& !search.trim().equals("")){

        		    list =
        		    service.searchDoctor(search);

        		} else {

        		    list =
        		    service.getAllDoctors();
        		}

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Doctors</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body style='background:#f4f6f9;'>");

     // SUCCESS MESSAGE

        String success =
        request.getParameter("success");

        if(success != null){

            out.println(

            "<div class='alert alert-success alert-dismissible fade show text-center m-3' role='alert'>"

            +

            "<strong>Success!</strong> Appointment Booked Successfully."

            +

            "<button type='button' class='btn-close' data-bs-dismiss='alert'></button>"

            +

            "</div>"

            );
        }
        
        out.println("<div class='container mt-5'>");

        out.println("<h2 class='text-center mb-4'>Doctors List</h2>");
       
        out.println(

        		"<form method='get' action='viewDoctors' class='mb-4'>"

        		+

        		"<div class='row'>"

        		+

        		"<div class='col-md-10'>"

        		+

        		"<input type='text' name='search' class='form-control' placeholder='Search Doctor or Specialization'>"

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
        
        
        out.println("<div class='row'>");

        for(DoctorModel d : list){

            out.println("<div class='col-md-4 mb-4'>");

            out.println("<div class='card shadow h-100'>");

            out.println("<div class='card-body'>");

            out.println("<h4 class='text-primary'>"
                    + d.getDoctorName()
                    + "</h4>");

            out.println("<p><b>Specialization :</b> "
                    + d.getSpecialization()
                    + "</p>");

            out.println("<p><b>Experience :</b> "
                    + d.getExperience()
                    + "</p>");

            out.println("<p><b>Fees :</b> ₹"
                    + d.getFees()
                    + "</p>");

            out.println("<p><b>Email :</b> "
                    + d.getEmail()
                    + "</p>");

            out.println("<p><b>Phone :</b> "
                    + d.getPhone()
                    + "</p>");

            out.println("<div class='d-flex gap-2'>");

         // PATIENT BUTTON
         if(role.equals("patient")){

             out.println(

             "<a href='bookAppointment?doctorId="
             + d.getDoctorId()
             + "' class='btn btn-primary w-100'>Book Appointment</a>"

             );
         }

         // ADMIN BUTTON
         if(role.equals("admin")){

             /*out.println(

             "<a href='deleteDoctor?doctorId="
             + d.getDoctorId()

             + "' class='btn btn-danger w-100' "

             +

             "onclick='return confirm(\"Are you sure?\")'>Delete Doctor</a>"

             );*/
        	 out.println(

        			 "<a href='updateDoctor?doctorId="
        			 + d.getDoctorId()

        			 + "' class='btn btn-warning w-50'>Update</a>"

        			 );

        			 out.println(

        			 "<a href='deleteDoctor?doctorId="
        			 + d.getDoctorId()

        			 + "' class='btn btn-danger w-50' "

        			 +

        			 "onclick='return confirm(\"Are you sure?\")'>Delete</a>"

        			 );


        	 
         }

         out.println("</div>");
            

            out.println("</div>");

            out.println("</div>");

            out.println("</div>");
        }

        out.println("</div>");

        out.println("</div>");

        
        out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'></script>");
        
        
        out.println("</body>");

        out.println("</html>");
    }
}
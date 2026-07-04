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

@WebServlet("/updateDoctor")
public class UpdateDoctorController
extends HttpServlet {

    // SHOW UPDATE FORM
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

        String role =
        (String)session.getAttribute("role");

        if(!role.equals("admin")){

            response.sendRedirect("Login.html");
            return;
        }

        int doctorId =

        Integer.parseInt(
        request.getParameter("doctorId"));

        DoctorService service =
                new DoctorServiceImpl();

        DoctorModel d =
        service.getDoctorById(doctorId);
        
        
        if(d == null){

            out.println(

            "<h2 style='color:red;text-align:center;margin-top:50px;'>Doctor Not Found</h2>"

            );

            return;
        }

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Update Doctor</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body style='background:#f4f6f9;'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='row justify-content-center'>");

        out.println("<div class='col-md-6'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header bg-warning'>");

        out.println("<h3>Update Doctor</h3>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<form action='updateDoctor' method='post'>");

        out.println(

        "<input type='hidden' name='doctorId' value='"
        + d.getDoctorId() + "'>"

        );

        out.println(

        "<input type='text' class='form-control mb-3' name='doctorName' value='"
        + d.getDoctorName()
        + "' required>"

        );

        out.println(

        "<input type='text' class='form-control mb-3' name='specialization' value='"
        + d.getSpecialization()
        + "' required>"

        );

        out.println(

        "<input type='text' class='form-control mb-3' name='experience' value='"
        + d.getExperience()
        + "' required>"

        );

        out.println(

        "<input type='number' class='form-control mb-3' name='fees' value='"
        + d.getFees()
        + "' required>"

        );

        out.println(

        "<input type='email' class='form-control mb-3' name='email' value='"
        + d.getEmail()
        + "' required>"

        );

        out.println(

        "<input type='text' class='form-control mb-3' name='phone' value='"
        + d.getPhone()
        + "' required>"

        );

        out.println(

        "<button class='btn btn-warning w-100'>Update Doctor</button>"

        );

        out.println("</form>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    // UPDATE DATA
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int doctorId =

        Integer.parseInt(
        request.getParameter("doctorId"));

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

        model.setDoctorId(doctorId);

        model.setDoctorName(doctorName);

        model.setSpecialization(specialization);

        model.setExperience(experience);

        model.setFees(fees);

        model.setEmail(email);

        model.setPhone(phone);

        DoctorService service =
                new DoctorServiceImpl();

        boolean b =
        service.updateDoctor(model);

        if(b){

            response.sendRedirect(
            "viewDoctors");

        } else {

            response.getWriter().println(

            "<h2 style='color:red;text-align:center;'>Doctor Not Updated</h2>"

            );
        }
    }
}
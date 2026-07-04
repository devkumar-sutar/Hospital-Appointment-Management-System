package org.hospital.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.hospital.model.PatientModel;
import org.hospital.services.PatientService;
import org.hospital.services.PatientServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterController extends HttpServlet {

   
	@Override
	protected void doGet(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/html");

	    PrintWriter out = response.getWriter();

	    out.println("<!DOCTYPE html>");
	    out.println("<html>");
	    out.println("<head>");

	    out.println("<title>Patient Register</title>");

	    out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

	    out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css'>");

	    out.println("<style>");

	    out.println("body{");
	    out.println("margin:0;");
	    out.println("padding:0;");
	    out.println("height:100vh;");
	    out.println("display:flex;");
	    out.println("justify-content:center;");
	    out.println("align-items:center;");
	    out.println("font-family:Arial,sans-serif;");
	    out.println("background:linear-gradient(rgba(11,61,145,0.75),rgba(11,61,145,0.75)),url('hospital.png');");
	    out.println("background-size:cover;");
	    out.println("background-position:center;");
	    out.println("}");

	    out.println(".register-card{");
	    out.println("width:100%;");
	   
	    out.println("max-width:450px;");
	    out.println("min-height:550px;");
	    out.println("margin-top:70px;");
	    out.println("border-radius:20px;");
	    out.println("overflow:hidden;");
	    out.println("background:rgba(255,255,255,0.12);");
	    out.println("backdrop-filter:blur(10px);");
	    out.println("border:1px solid rgba(255,255,255,0.2);");
	    out.println("box-shadow:0 8px 32px rgba(0,0,0,0.3);");
	    out.println("animation:fadeIn 1s ease;");
	    out.println("}");

	    out.println(".card-header{");
	    out.println("background:transparent;");
	    out.println("text-align:center;");
	    out.println("padding:25px;");
	    out.println("color:white;");
	    out.println("border:none;");
	    out.println("}");

	    out.println(".card-header h2{");
	    out.println("font-weight:bold;");
	    out.println("margin-top:10px;");
	    out.println("}");

	    out.println(".card-body{");
	    out.println("padding:30px;");
	    out.println("}");

	    out.println(".form-label{");
	    out.println("color:white;");
	    out.println("font-weight:500;");
	    out.println("}");

	    out.println(".form-control{");
	    out.println("height:50px;");
	    out.println("border-radius:12px;");
	    out.println("border:none;");
	    out.println("background:rgba(255,255,255,0.9);");
	    out.println("}");

	    out.println(".form-control:focus{");
	    out.println("box-shadow:0 0 10px rgba(255,255,255,0.6);");
	    out.println("}");

	    out.println(".btn-register{");
	    out.println("height:50px;");
	    out.println("border:none;");
	    out.println("border-radius:12px;");
	    out.println("background:#FFD700;");
	    out.println("color:black;");
	    out.println("font-size:18px;");
	    out.println("font-weight:bold;");
	    out.println("transition:0.4s;");
	    out.println("}");

	    out.println(".btn-register:hover{");
	    out.println("background:white;");
	    out.println("transform:translateY(-2px);");
	    out.println("}");

	    out.println(".login-link{");
	    out.println("color:#FFD700;");
	    out.println("text-decoration:none;");
	    out.println("font-weight:500;");
	    out.println("}");

	    out.println(".login-link:hover{");
	    out.println("color:white;");
	    out.println("text-decoration:underline;");
	    out.println("}");

	    out.println(".bottom-text{");
	    out.println("color:white;");
	    out.println("}");

	    out.println(".register-icon{");
	    out.println("font-size:55px;");
	    out.println("color:#FFD700;");
	    out.println("}");

	    out.println("@keyframes fadeIn{");
	    out.println("from{opacity:0;transform:translateY(30px);}");
	    out.println("to{opacity:1;transform:translateY(0);}");
	    out.println("}");

	    out.println("</style>");

	    out.println("</head>");
	    out.println("<body>");

	    out.println("<div class='card register-card'>");

	    // Header
	    out.println("<div class='card-header'>");

	    out.println("<i class='bi bi-person-plus-fill register-icon'></i>");

	    out.println("<h2>Patient Register</h2>");

	    out.println("<p>Create Your Hospital Account</p>");

	    out.println("</div>");

	    // Body
	    out.println("<div class='card-body'>");

	    out.println("<form action='register' method='post'>");

	    // Full Name
	    out.println("<div class='mb-3'>");

	    out.println("<label class='form-label'>Full Name</label>");

	    out.println("<input type='text' class='form-control' name='fullName' placeholder='Enter Full Name' required>");

	    out.println("</div>");

	    // Email
	    out.println("<div class='mb-3'>");

	    out.println("<label class='form-label'>Email Address</label>");

	    out.println("<input type='email' class='form-control' name='email' placeholder='Enter Email Address' required>");

	    out.println("</div>");

	    // Phone
	    out.println("<div class='mb-3'>");

	    out.println("<label class='form-label'>Phone Number</label>");

	    out.println("<input type='text' class='form-control' name='phone' placeholder='Enter Phone Number' required>");

	    out.println("</div>");

	    // Password
	    out.println("<div class='mb-4'>");

	    out.println("<label class='form-label'>Password</label>");

	    out.println("<input type='password' class='form-control' name='password' placeholder='Enter Password' required>");

	    out.println("</div>");

	    // Button
	    out.println("<div class='d-grid'>");

	    out.println("<button type='submit' class='btn btn-register'>");

	    out.println("Register");

	    out.println("</button>");

	    out.println("</div>");

	    out.println("</form>");

	    // Login Link
	    out.println("<div class='text-center mt-4 bottom-text'>");

	    out.println("<p>Already have an account? ");

	    out.println("<a href='Login.html' class='login-link'>Login Here</a>");

	    out.println("</p>");

	    out.println("</div>");

	    out.println("</div>");

	    out.println("</div>");

	    out.println("</body>");
	    out.println("</html>");
	}
	

    // SAVE DATA (POST)
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");

        PatientModel model = new PatientModel();
        model.setFullName(fullName);
        model.setEmail(email);
        model.setPhone(phone);
        model.setPassword(password);
        model.setRole("patient");

        PatientService service = new PatientServiceImpl();

        boolean b = service.isRegisterPatient(model);

        if (b) {
            response.sendRedirect("Login.html");
        } else {
            response.getWriter().println("Registration Failed");
        }
    }
}
package org.hospital.controller;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.hospital.services.ManagePatientServiceImpl;

import org.hospital.services.*;

@WebServlet("/DeletePatient")
public class DeletePatientController extends HttpServlet {
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int patientId=Integer.parseInt(request.getParameter("patientId"));
		
		ManagePatientService service=new ManagePatientServiceImpl();
		boolean b=service.deletePatient(patientId);
		
		if(b) {
			response.sendRedirect("ManagePatient");
			
		}else {
			response.getWriter().println("Patient Not Deleted");
		}
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

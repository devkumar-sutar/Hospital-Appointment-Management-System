package org.hospital.model;

import lombok.Getter;


import lombok.Setter;

@Getter
@Setter
public class AppointmentModel {

    private int appointmentId;

    private int patientId;

    private int doctorId;

    private String appointmentDate;

    private String symptoms;

    private int status;
    
    private String doctorName;
    
    private String specialization;
    
    private String patientName;

	
}
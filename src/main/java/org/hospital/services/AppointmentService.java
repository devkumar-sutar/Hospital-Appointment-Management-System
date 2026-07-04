package org.hospital.services;

import org.hospital.model.AppointmentModel;

import java.util.*;
public interface AppointmentService {

    public boolean isBookAppointment(
            AppointmentModel model);
    
    public List<AppointmentModel>
    getAppointmentsByPatient(int patientId);
    
    public List<AppointmentModel>
    getAllAppointments();

    public boolean
    updateAppointmentStatus(
    int appointmentId,
    int status);
    
    public boolean
    cancelAppointment(
    int appointmentId,
    int patientId);
    
}
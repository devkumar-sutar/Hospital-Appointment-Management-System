package org.hospital.services;

import org.hospital.model.AppointmentModel;

import org.hospital.repository.AppointmentRepository;
import org.hospital.repository.AppointmentRepositoryImpl;
import java.util.*;
public class AppointmentServiceImpl
implements AppointmentService {

    AppointmentRepository repo =
            new AppointmentRepositoryImpl();

    @Override
    public boolean isBookAppointment(
            AppointmentModel model) {

        return repo.isBookAppointment(model);
    }
    
    @Override
    public List<AppointmentModel>
    getAppointmentsByPatient(int patientId) {

        return repo.getAppointmentsByPatient(patientId);
    }
    
    
    @Override
    public List<AppointmentModel>
    getAllAppointments() {

        return repo.getAllAppointments();
    }

    @Override
    public boolean
    updateAppointmentStatus(
    int appointmentId,
    int status) {

        return repo.updateAppointmentStatus(
                appointmentId,
                status);
    }
    
    @Override
    public boolean
    cancelAppointment(
    int appointmentId,
    int patientId) {

        return repo.cancelAppointment(
                appointmentId,
                patientId);
    }
    
    
}
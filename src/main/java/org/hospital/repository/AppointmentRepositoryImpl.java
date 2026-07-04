package org.hospital.repository;

import org.hospital.model.AppointmentModel;
import java.util.*;
public class AppointmentRepositoryImpl
extends DBConnection
implements AppointmentRepository {

    @Override
    public boolean isBookAppointment(
            AppointmentModel model) {

        try {

            ps = con.prepareStatement(

            "insert into appointments(patient_id,doctor_id,appointment_date,symptoms,status) values(?,?,?,?,?)"

            );

            ps.setInt(1,
                    model.getPatientId());

            ps.setInt(2,
                    model.getDoctorId());

            ps.setString(3,
                    model.getAppointmentDate());

            ps.setString(4,
                    model.getSymptoms());

            ps.setInt(5,
                    model.getStatus());

            int value =
                    ps.executeUpdate();

            return value > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    
    @Override
    public List<AppointmentModel>
    getAppointmentsByPatient(int patientId) {

        List<AppointmentModel> list =
                new ArrayList<>();

        try {

            ps = con.prepareStatement(

            "select a.*, d.doctor_name, d.specialization from appointments a inner join doctors d on a.doctor_id=d.doctor_id where a.patient_id=?"

            );

            ps.setInt(1, patientId);

            rs = ps.executeQuery();

            while(rs.next()) {

                AppointmentModel model =
                        new AppointmentModel();

                model.setAppointmentId(
                        rs.getInt("appointment_id"));

                model.setDoctorId(
                        rs.getInt("doctor_id"));

                model.setPatientId(
                        rs.getInt("patient_id"));

                model.setSymptoms(
                        rs.getString("symptoms"));

                model.setAppointmentDate(
                        rs.getString("appointment_date"));

                model.setStatus(
                        rs.getInt("status"));

                model.setDoctorName(
                        rs.getString("doctor_name"));

                model.setSpecialization(
                        rs.getString("specialization"));

                list.add(model);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    
    
    @Override
    public List<AppointmentModel>
    getAllAppointments() {

        List<AppointmentModel> list =
                new ArrayList<>();

        try {

            ps = con.prepareStatement(

            "select a.*, u.full_name, d.doctor_name from appointments a inner join users u on a.patient_id=u.user_id inner join doctors d on a.doctor_id=d.doctor_id"

            );

            rs = ps.executeQuery();

            while(rs.next()) {

                AppointmentModel model =
                        new AppointmentModel();

                model.setAppointmentId(
                        rs.getInt("appointment_id"));

                model.setPatientId(
                        rs.getInt("patient_id"));

                model.setDoctorId(
                        rs.getInt("doctor_id"));

                model.setAppointmentDate(
                        rs.getString("appointment_date"));

                model.setSymptoms(
                        rs.getString("symptoms"));

                model.setStatus(
                        rs.getInt("status"));

                model.setDoctorName(
                        rs.getString("doctor_name"));

                model.setPatientName(
                        rs.getString("full_name"));

                list.add(model);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean
    updateAppointmentStatus(
    int appointmentId,
    int status) {

        try {

            ps = con.prepareStatement(

            "update appointments set status=? where appointment_id=?"

            );

            ps.setInt(1, status);

            ps.setInt(2, appointmentId);

            int value =
                    ps.executeUpdate();

            return value > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    
    @Override
    public boolean
    cancelAppointment(
    int appointmentId,
    int patientId) {

        try {

            ps = con.prepareStatement(

            "delete from appointments where appointment_id=? and patient_id=? and status=0"

            );

            ps.setInt(1, appointmentId);

            ps.setInt(2, patientId);

            int value =
                    ps.executeUpdate();

            return value > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    
    
    
}
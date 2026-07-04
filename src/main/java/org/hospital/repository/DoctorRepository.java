package org.hospital.repository;

import java.util.List;

import org.hospital.model.DoctorModel;

public interface DoctorRepository {

    public boolean isAddDoctor(
            DoctorModel model);

    public List<DoctorModel>
    getAllDoctors();
    
    public List<DoctorModel>
    searchDoctor(String name);
    
    public DoctorModel
    getDoctorById(int doctorId);

    public boolean
    updateDoctor(DoctorModel model);
    
}
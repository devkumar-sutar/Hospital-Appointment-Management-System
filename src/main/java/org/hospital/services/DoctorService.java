package org.hospital.services;

import java.util.List;


import org.hospital.model.DoctorModel;

public interface DoctorService {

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
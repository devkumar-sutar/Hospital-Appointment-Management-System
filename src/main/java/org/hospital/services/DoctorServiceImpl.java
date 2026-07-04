package org.hospital.services;

import java.util.List;


import org.hospital.model.DoctorModel;
import org.hospital.repository.DoctorRepository;
import org.hospital.repository.DoctorRepositoryImpl;

public class DoctorServiceImpl
implements DoctorService {

    DoctorRepository repo =
            new DoctorRepositoryImpl();

    @Override
    public boolean isAddDoctor(
            DoctorModel model) {

        return repo.isAddDoctor(model);
    }

    @Override
    public List<DoctorModel>
    getAllDoctors() {

        return repo.getAllDoctors();
    }
    
    
    @Override
    public List<DoctorModel>
    searchDoctor(String name) {

        return repo.searchDoctor(name);
    }
    
    
    @Override
    public DoctorModel
    getDoctorById(int doctorId) {

        return repo.getDoctorById(doctorId);
    }

    @Override
    public boolean
    updateDoctor(DoctorModel model) {

        return repo.updateDoctor(model);
    }
}
package org.hospital.services;

import org.hospital.model.PatientModel;

import org.hospital.repository.PatientRepository;
import org.hospital.repository.PatientRepositoryImpl;

public class PatientServiceImpl implements PatientService 
{

    PatientRepository repo =
            new PatientRepositoryImpl();

    @Override
    public boolean isRegisterPatient(
            PatientModel model) {

        return repo.isRegisterPatient(model);
    }
}
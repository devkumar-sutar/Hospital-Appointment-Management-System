package org.hospital.repository;

import org.hospital.model.PatientModel;

public interface PatientRepository {

    // Register Patient
    public boolean isRegisterPatient(
            PatientModel model);

}
package org.hospital.services;
import java.util.List;

import org.hospital.model.ManagePatientModel;
import org.hospital.repository.ManagePatientRepositoryImpl;
import org.hospital.repository.*;

public class ManagePatientServiceImpl
implements ManagePatientService{

	ManagePatientRepository repo=new ManagePatientRepositoryImpl();
	
	@Override
	public List<ManagePatientModel> getAllPatients() {
		return repo.getAllPatients();
	}

	@Override
	public boolean deletePatient(int patient_id) {
		return repo.deletePatient(patient_id);
		
	}

	
	
}

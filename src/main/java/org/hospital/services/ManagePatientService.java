package org.hospital.services;
import java.util.List;

import org.hospital.model.ManagePatientModel;


public interface ManagePatientService {

		public List<ManagePatientModel>getAllPatients();
		public boolean deletePatient(int patient_id);
	
}

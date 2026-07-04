package org.hospital.repository;

import org.hospital.model.ManagePatientModel;
import java.util.*;
public interface ManagePatientRepository {

	public List<ManagePatientModel>getPatientById(int patientId);
	public List<ManagePatientModel>getAllPatients();
	
	public boolean deletePatient(int patient_id);
	
	 public List<ManagePatientModel>
	    searchPatient(String name);
	 
	 
	
}

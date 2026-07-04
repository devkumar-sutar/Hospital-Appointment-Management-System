package org.hospital.repository;

import java.util.ArrayList;
import java.util.List;

import org.hospital.model.ManagePatientModel;

public class ManagePatientRepositoryImpl extends DBConnection
implements ManagePatientRepository {

	@Override
	public List<ManagePatientModel>getAllPatients(){
		
		List<ManagePatientModel> list=new ArrayList<>();
		try {
			
			ps=con.prepareStatement("select user_id, full_name, email, phone FROM users WHERE role='patient';");
			
			
			rs=ps.executeQuery();
			while(rs.next())
			{
				ManagePatientModel model=new ManagePatientModel();
				model.setUser_id(rs.getInt("user_id"));
				model.setFull_name(rs.getString("full_name"));
				model.setPatient_email(rs.getString("email"));
				model.setContact(rs.getString("phone"));
				
				list.add(model);
				
				
			}
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return list;
	}

	

	@Override
	public boolean deletePatient(int patient_id) {

		try {
			ps=con.prepareStatement("delete from users where user_id=?");
			ps.setInt(1, patient_id);
			int value=ps.executeUpdate();
			
			return value >0;
			
		
		}catch(Exception e) {
			
		  e.printStackTrace();
		return false;
		}
	}



	@Override
	public List<ManagePatientModel> getPatientById(int patientId) {
		// TODO Auto-generated method stub
		return null;
	}



	@Override
	public List<ManagePatientModel> searchPatient(String name) {

	    List<ManagePatientModel> list =
	            new ArrayList<>();

	    try {

	        ps = con.prepareStatement(

	        "select user_id, full_name, email, phone " +

	        "from users where role='patient' " +

	        "and (full_name like ? or user_id like ?)"

	        );

	        ps.setString(1, "%" + name + "%");

	        ps.setString(2, "%" + name + "%");

	        rs = ps.executeQuery();

	        while(rs.next()) {

	            ManagePatientModel model =
	                    new ManagePatientModel();

	            model.setUser_id(
	                    rs.getInt("user_id")
	            );

	            model.setFull_name(
	                    rs.getString("full_name")
	            );

	            model.setPatient_email(
	                    rs.getString("email")
	            );

	            model.setContact(
	                    rs.getString("phone")
	            );

	            list.add(model);
	        }

	    } catch(Exception e) {

	        e.printStackTrace();
	    }

	    return list;
	}



	
	
	
	

	
	
}

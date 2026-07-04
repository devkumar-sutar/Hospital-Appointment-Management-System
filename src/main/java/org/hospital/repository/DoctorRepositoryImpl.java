package org.hospital.repository;

import org.hospital.model.DoctorModel;

import java.util.ArrayList;
import java.util.List;

public class DoctorRepositoryImpl
extends DBConnection
implements DoctorRepository {

    @Override
    public boolean isAddDoctor(
            DoctorModel model) {

        try {

            ps = con.prepareStatement(

            "insert into doctors(doctor_name,specialization,experience,fees,email,phone) values(?,?,?,?,?,?)"

            );

            ps.setString(1,
                    model.getDoctorName());

            ps.setString(2,
                    model.getSpecialization());

            ps.setString(3,
                    model.getExperience());

            ps.setDouble(4,
                    model.getFees());

            ps.setString(5,
                    model.getEmail());

            ps.setString(6,
                    model.getPhone());

            int value =
                    ps.executeUpdate();

            return value > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    
    @Override
    public List<DoctorModel>
    getAllDoctors() {

        List<DoctorModel> list =
                new ArrayList<>();

        try {

            ps = con.prepareStatement(
            "select * from doctors");

            rs = ps.executeQuery();

            while(rs.next()) {

                DoctorModel model =
                        new DoctorModel();

                model.setDoctorId(
                        rs.getInt("doctor_id"));

                model.setDoctorName(
                        rs.getString("doctor_name"));

                model.setSpecialization(
                        rs.getString("specialization"));

                model.setExperience(
                        rs.getString("experience"));

                model.setFees(
                        rs.getDouble("fees"));

                model.setEmail(
                        rs.getString("email"));

                model.setPhone(
                        rs.getString("phone"));

                list.add(model);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

	
	@Override
	public List<DoctorModel>
	searchDoctor(String name) {

	    List<DoctorModel> list =
	            new ArrayList<>();

	    try {

	        ps = con.prepareStatement(

	        "select * from doctors where doctor_name like ? or specialization like ?"

	        );

	        ps.setString(1,
	                "%" + name + "%");

	        ps.setString(2,
	                "%" + name + "%");

	        rs = ps.executeQuery();

	        while(rs.next()) {

	            DoctorModel model =
	                    new DoctorModel();

	            model.setDoctorId(
	                    rs.getInt("doctor_id"));

	            model.setDoctorName(
	                    rs.getString("doctor_name"));

	            model.setSpecialization(
	                    rs.getString("specialization"));

	            model.setExperience(
	                    rs.getString("experience"));

	            model.setFees(
	                    rs.getDouble("fees"));

	            model.setEmail(
	                    rs.getString("email"));

	            model.setPhone(
	                    rs.getString("phone"));

	           
	            list.add(model);
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return list;
	}

	
	@Override
	public DoctorModel
	getDoctorById(int doctorId) {

	    DoctorModel model = null;

	    try {

	        ps = con.prepareStatement(

	        "select * from doctors where doctor_id=?"

	        );

	        ps.setInt(1, doctorId);

	        rs = ps.executeQuery();

	        if(rs.next()) {

	            model = new DoctorModel();

	            model.setDoctorId(
	                    rs.getInt("doctor_id"));

	            model.setDoctorName(
	                    rs.getString("doctor_name"));

	            model.setSpecialization(
	                    rs.getString("specialization"));

	            model.setExperience(
	                    rs.getString("experience"));

	            model.setFees(
	                    rs.getDouble("fees"));

	            model.setEmail(
	                    rs.getString("email"));

	            model.setPhone(
	                    rs.getString("phone"));

	            
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return model;
	}
	@Override
	public boolean
	updateDoctor(DoctorModel model) {

	    try {

	        ps = con.prepareStatement(

	        "update doctors set doctor_name=?, specialization=?, experience=?, fees=?, email=?, phone=? where doctor_id=?"

	        );

	        ps.setString(1,
	                model.getDoctorName());

	        ps.setString(2,
	                model.getSpecialization());

	        ps.setString(3,
	                model.getExperience());

	        ps.setDouble(4,
	                model.getFees());

	        ps.setString(5,
	                model.getEmail());

	        ps.setString(6,
	                model.getPhone());

	        ps.setInt(7,
	                model.getDoctorId());

	        int value =
	                ps.executeUpdate();

	        return value > 0;

	    } catch (Exception e) {

	        e.printStackTrace();

	        return false;
	    }
	}
	
	
	
	
}
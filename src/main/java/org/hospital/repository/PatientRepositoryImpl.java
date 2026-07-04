package org.hospital.repository;

import org.hospital.model.PatientModel;

public class PatientRepositoryImpl
extends DBConnection
implements PatientRepository {

    @Override
    public boolean isRegisterPatient(
            PatientModel model) {

        try {

            ps = con.prepareStatement(
            "insert into users(full_name,email,password,phone,role) values(?,?,?,?,?)");

            ps.setString(1,
                    model.getFullName());

            ps.setString(2,
                    model.getEmail());

            ps.setString(3,
                    model.getPassword());

            ps.setString(4,
                    model.getPhone());

            ps.setString(5,
                    model.getRole());

            int value =
                    ps.executeUpdate();

            if (value > 0) {

                return true;

            } else {

                return false;
            }

        } catch (Exception e) {

        	e.printStackTrace();
            System.out.println("DB ERROR: " + e.getMessage());
          

            return false;
        }
    }
}
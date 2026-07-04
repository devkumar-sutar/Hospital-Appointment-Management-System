package org.hospital.model;
import lombok.*;

@Setter
@Getter
public class PatientModel {

    private int userId;
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private String role;


}
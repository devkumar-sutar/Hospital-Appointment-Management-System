package org.hospital.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoctorModel {

    private int doctorId;

    private String doctorName;

    private String specialization;

    private String experience;

    private double fees;

    private String email;

    private String phone;
}
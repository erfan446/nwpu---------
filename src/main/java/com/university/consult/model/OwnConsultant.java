package com.university.consult.model;

public class OwnConsultant extends Consultant {
    private String school;

    public OwnConsultant(String idNumber, String name, String phone, String school, String bio) {
        super(idNumber, name, phone, bio);
        this.school = school;
    }

    public String getSchool() { return school; }
    public void setSchool(String school) { this.school = school; }

    @Override
    public String getType() { return "OwnConsultant"; }
}

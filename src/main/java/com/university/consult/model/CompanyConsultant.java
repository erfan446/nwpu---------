package com.university.consult.model;

public class CompanyConsultant extends Consultant {
    private String company;

    public CompanyConsultant(String idNumber, String name, String phone, String company, String bio) {
        super(idNumber, name, phone, bio);
        this.company = company;
    }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    @Override
    public String getType() { return "CompanyConsultant"; }
}

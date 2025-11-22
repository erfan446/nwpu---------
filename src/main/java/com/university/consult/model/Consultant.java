package com.university.consult.model;

public abstract class Consultant {
    private final String idNumber;
    private String name;
    private String phone;
    private String bio;

    protected Consultant(String idNumber, String name, String phone, String bio) {
        this.idNumber = idNumber;
        this.name = name;
        this.phone = phone;
        this.bio = bio;
    }

    public String getIdNumber() { return idNumber; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getBio() { return bio; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setBio(String bio) { this.bio = bio; }

    public abstract String getType();
}

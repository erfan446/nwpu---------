package com.university.consult.model;

public class Room {
    private final String code; // unique code e.g. R101
    private Campus campus;
    private String building;
    private String roomNumber;

    public Room(String code, Campus campus, String building, String roomNumber) {
        this.code = code;
        this.campus = campus;
        this.building = building;
        this.roomNumber = roomNumber;
    }

    public String getCode() { return code; }
    public Campus getCampus() { return campus; }
    public String getBuilding() { return building; }
    public String getRoomNumber() { return roomNumber; }

    public void setCampus(Campus campus) { this.campus = campus; }
    public void setBuilding(String building) { this.building = building; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
}

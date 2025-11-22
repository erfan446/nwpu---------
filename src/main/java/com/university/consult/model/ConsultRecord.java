package com.university.consult.model;

import java.time.LocalDateTime;

public class ConsultRecord {
    private final long id;
    private final Consultant consultant;
    private final Student student;
    private final Room room;
    private final LocalDateTime startTime;
    private LocalDateTime endTime;
    private String question;
    private String conclusion;

    public ConsultRecord(long id, Consultant consultant, Student student, Room room, LocalDateTime startTime) {
        this.id = id;
        this.consultant = consultant;
        this.student = student;
        this.room = room;
        this.startTime = startTime;
    }

    public long getId() { return id; }
    public Consultant getConsultant() { return consultant; }
    public Student getStudent() { return student; }
    public Room getRoom() { return room; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public String getQuestion() { return question; }
    public String getConclusion() { return conclusion; }

    public void finalizeRecord(LocalDateTime endTime, String question, String conclusion) {
        this.endTime = endTime;
        this.question = question;
        this.conclusion = conclusion;
    }
}

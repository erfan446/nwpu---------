package com.university.consult.repository;

import com.university.consult.model.Student;
import java.util.*;

public class StudentRepository {
    private final Map<String, Student> byId = new HashMap<>();
    private final Map<String, Student> byName = new HashMap<>();

    public void add(Student s) {
        byId.put(s.getStudentId(), s);
        byName.put(s.getName(), s);
    }

    public Student findByName(String name) { return byName.get(name); }
    public Student findById(String id) { return byId.get(id); }
    public Collection<Student> findAll() { return byId.values(); }
}

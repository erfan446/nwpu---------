package com.university.consult.repository;

import com.university.consult.model.Consultant;
import java.util.*;

public class ConsultantRepository {
    private final Map<String, Consultant> byName = new HashMap<>();
    private final Map<String, Consultant> byIdNumber = new HashMap<>();

    public void add(Consultant c) {
        byName.put(c.getName(), c);
        byIdNumber.put(c.getIdNumber(), c);
    }

    public Consultant findByName(String name) { return byName.get(name); }
    public Collection<Consultant> findAll() { return byName.values(); }
}

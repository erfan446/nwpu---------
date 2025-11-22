package com.university.consult.repository;

import com.university.consult.model.ConsultRecord;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class ConsultRecordRepository {
    private final Map<Long, ConsultRecord> records = new LinkedHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public ConsultRecord createRecord(com.university.consult.model.Consultant consultant,
                                      com.university.consult.model.Student student,
                                      com.university.consult.model.Room room,
                                      java.time.LocalDateTime startTime) {
        long id = idGen.getAndIncrement();
        ConsultRecord cr = new ConsultRecord(id, consultant, student, room, startTime);
        records.put(id, cr);
        return cr;
    }

    public ConsultRecord findById(long id) { return records.get(id); }
    public Collection<ConsultRecord> findAll() { return records.values(); }
}

package com.university.consult.repository;

import com.university.consult.model.Room;
import java.util.*;

public class RoomRepository {
    private final Map<String, Room> byCode = new HashMap<>();

    public void add(Room r) { byCode.put(r.getCode(), r); }
    public Room findByCode(String code) { return byCode.get(code); }
    public Collection<Room> findAll() { return byCode.values(); }
}

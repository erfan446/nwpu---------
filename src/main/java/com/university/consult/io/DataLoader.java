package com.university.consult.io;

import com.university.consult.model.*;
import com.university.consult.repository.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DataLoader {
    public static void load(String filePath, ConsultantRepository cRepo, RoomRepository rRepo) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                String type = parts[0];
                switch (type) {
                    case "OWN_CONSULTANT":
                        cRepo.add(new OwnConsultant(parts[1], parts[2], parts[3], parts[4], parts[5]));
                        break;
                    case "COMPANY_CONSULTANT":
                        cRepo.add(new CompanyConsultant(parts[1], parts[2], parts[3], parts[4], parts[5]));
                        break;
                    case "ROOM":
                        Campus campus = Campus.valueOf(parts[2]);
                        rRepo.add(new Room(parts[1], campus, parts[3], parts[4]));
                        break;
                    default:
                        // ignore unknown
                }
            }
        }
    }
}

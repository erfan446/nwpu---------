package com.university.consult.export;

import com.university.consult.model.ConsultRecord;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

public class TxtExportStrategy implements ExportStrategy {
    @Override
    public void export(Collection<ConsultRecord> records, String filePath) throws IOException {
        try (FileWriter fw = new FileWriter(filePath)) {
            for (ConsultRecord r : records) {
                fw.write(r.getId() + "_" + r.getConsultant().getName() + "_" + r.getStudent().getName() + "_" + r.getRoom().getCode() + "_" + r.getStartTime() + "_" + r.getEndTime() + "_" + safe(r.getQuestion()) + "_" + safe(r.getConclusion()) + "\n");
            }
        }
    }

    private String safe(String v) { return v == null ? "" : v.replace("_", " "); }
}

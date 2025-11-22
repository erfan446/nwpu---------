package com.university.consult.export;

import com.university.consult.model.ConsultRecord;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

public class JsonExportStrategy implements ExportStrategy {
    @Override
    public void export(Collection<ConsultRecord> records, String filePath) throws IOException {
        try (FileWriter fw = new FileWriter(filePath)) {
            fw.write("[\n");
            boolean first = true;
            for (ConsultRecord r : records) {
                if (!first) fw.write(",\n");
                first = false;
                fw.write("  {\n");
                fw.write("    \"id\": " + r.getId() + ",\n");
                fw.write("    \"consultant\": \"" + r.getConsultant().getName() + "\",\n");
                fw.write("    \"student\": \"" + r.getStudent().getName() + "\",\n");
                fw.write("    \"room\": \"" + r.getRoom().getCode() + "\",\n");
                fw.write("    \"startTime\": \"" + r.getStartTime() + "\",\n");
                fw.write("    \"endTime\": \"" + r.getEndTime() + "\",\n");
                fw.write("    \"question\": \"" + safe(r.getQuestion()) + "\",\n");
                fw.write("    \"conclusion\": \"" + safe(r.getConclusion()) + "\"\n");
                fw.write("  }");
            }
            fw.write("\n]");
        }
    }

    private String safe(String v) { return v == null ? "" : v.replace("\"", "\\\""); }
}

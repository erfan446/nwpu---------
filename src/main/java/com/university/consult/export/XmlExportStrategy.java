package com.university.consult.export;

import com.university.consult.model.ConsultRecord;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

public class XmlExportStrategy implements ExportStrategy {
    @Override
    public void export(Collection<ConsultRecord> records, String filePath) throws IOException {
        try (FileWriter fw = new FileWriter(filePath)) {
            fw.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            fw.write("<consultRecords>\n");
            for (ConsultRecord r : records) {
                fw.write("  <record id=\"" + r.getId() + "\">\n");
                fw.write("    <consultant>" + r.getConsultant().getName() + "</consultant>\n");
                fw.write("    <student>" + r.getStudent().getName() + "</student>\n");
                fw.write("    <room>" + r.getRoom().getCode() + "</room>\n");
                fw.write("    <startTime>" + r.getStartTime() + "</startTime>\n");
                fw.write("    <endTime>" + r.getEndTime() + "</endTime>\n");
                fw.write("    <question>" + wrap(r.getQuestion()) + "</question>\n");
                fw.write("    <conclusion>" + wrap(r.getConclusion()) + "</conclusion>\n");
                fw.write("  </record>\n");
            }
            fw.write("</consultRecords>\n");
        }
    }

    private String wrap(String v) { return v == null ? "" : v.replace("<", "&lt;").replace(">", "&gt;"); }
}

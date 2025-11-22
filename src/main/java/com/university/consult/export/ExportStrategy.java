package com.university.consult.export;

import com.university.consult.model.ConsultRecord;
import java.io.IOException;
import java.util.Collection;

public interface ExportStrategy {
    void export(Collection<ConsultRecord> records, String filePath) throws IOException;
}

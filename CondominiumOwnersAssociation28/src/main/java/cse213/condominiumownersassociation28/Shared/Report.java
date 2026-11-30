package cse213.condominiumownersassociation28.Shared;

import java.time.LocalDateTime;

public abstract class Report implements TextExportable {
    protected String reportId;
    protected String generatedBy;
    protected LocalDateTime generatedTimestamp;
    protected String fileName;

    public Report() {
    }

    public Report(String reportId, String generatedBy, LocalDateTime generatedTimestamp, String fileName) {
        this.reportId = reportId;
        this.generatedBy = generatedBy;
        this.generatedTimestamp = generatedTimestamp;
        this.fileName = fileName;
    }

    public abstract void generateReport();

    @Override
    public boolean exportToTextFile(String folderPath) {
        
        return false;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getGeneratedBy() {
        return generatedBy;
    }

    public void setGeneratedBy(String generatedBy) {
        this.generatedBy = generatedBy;
    }

    public LocalDateTime getGeneratedTimestamp() {
        return generatedTimestamp;
    }

    public void setGeneratedTimestamp(LocalDateTime generatedTimestamp) {
        this.generatedTimestamp = generatedTimestamp;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}

package com.ias.di.models;

public class ReportGenerator {
    private final DISaver saver;

    public ReportGenerator(DISaver saver) {
        this.saver = saver;
    }

    // public void setSaver(DISaver saver) {
        // this.saver = saver;
    // }
    
    public void generateAndSave(String reportContents) {
        saver.save(reportContents);
    }
}

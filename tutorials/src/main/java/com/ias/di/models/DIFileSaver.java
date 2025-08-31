package com.ias.di.models;

public class DIFileSaver implements DISaver {
    public void save(String contents) {
        System.out.println("Saving contents to file: " + contents);
    }
}

package com.ias.di.models;

public class DIExternalAPISaver implements DISaver {
    public void save(String contents) {
        System.out.println("Saving contents to API: " + contents);
    }   
}

package com.ias.adapter.residence.models.v1;

public class CustAddress implements Address {

    private String address;

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getAddress() {
        return address;
    }
    
}

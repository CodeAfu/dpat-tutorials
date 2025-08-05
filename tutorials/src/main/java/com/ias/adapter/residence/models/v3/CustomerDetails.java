package com.ias.adapter.residence.models.v3;

import com.ias.adapter.residence.models.v1.Address;
import com.ias.adapter.residence.models.v1.CustAddress;

public class CustomerDetails implements DetailedAddress, Address {

    private String no;
    private String road;
    private String area;
    private String city;
    private String state;
    private String postcode;
    private String country;
    private Address address = new CustAddress();

    public CustomerDetails(String address) {
        this.setAddress(address);
    }

    public void setAddress(String address) {
        this.address.setAddress(address);

        this.no = address.split(",")[0];
        this.road = address.split(",")[1];
        this.area = address.split(",")[2];
        this.city = address.split(",")[3];
        this.state = address.split(",")[4];
        this.postcode = address.split(",")[5];
        this.country = address.split(",")[6];
    }

    public String getAddress() {
        return this.address.getAddress();
    }
    public String getNo() {
        return no;
    }
    public void setNo(String no) {
        this.no = no;
    }
    public String getRoad() {
        return road;
    }
    public void setRoad(String road) {
        this.road = road;
    }
    public String getArea() {
        return area;
    }
    public void setArea(String area) {
        this.area = area;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }
    public String getPostcode() {
        return postcode;
    }
    public void setPostcode(String postCode) {
        this.postcode = postCode;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }

}

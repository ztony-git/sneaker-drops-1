package com.pluralsight.sneakerdrops.models;

public class Brand {
    private int brandId;
    private String name;
    private String city;
    private String country;

    public Brand() {}

    public Brand(int brandId, String name, String city, String country) {
        this.brandId = brandId;
        this.name = name;
        this.city = city;
        this.country = country;
    }

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}

package org.main.btrc_simulating_website_project;

import java.io.Serializable;


public final class Location implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String division;
    private final String district;
    private final String upazila;

    public Location(String division, String district, String upazila) {
        this.division = division;
        this.district = district;
        this.upazila = upazila;
    }

    public String getDivision() { return division; }
    public String getDistrict() { return district; }
    public String getUpazila() { return upazila; }

    @Override
    public String toString() {
        return upazila + ", " + district + ", " + division;
    }
}

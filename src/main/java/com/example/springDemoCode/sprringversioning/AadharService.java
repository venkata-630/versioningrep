package com.example.springDemoCode.sprringversioning;

import org.springframework.stereotype.Service;

@Service
public class AadharService {


    public Aadhar getAadharV1() {
        return new Aadhar(123456789012L, "Gopi", "Andhra Pradesh", "2000-01-01");
    }

    public Aadhar getAadharV2() {
        // Version 2 adds enhanced data
        return new Aadhar(123456789012L, "Venkata Gopi", "Andhra Pradesh, India", "2000-01-01");
    }

    public Aadhar saveAadhar(Aadhar aadhar) {
        aadhar.setAddress(aadhar.getAddress() + " (Verified)");
        return aadhar;
    }
}

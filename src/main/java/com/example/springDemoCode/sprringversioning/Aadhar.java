package com.example.springDemoCode.sprringversioning;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JacksonXmlRootElement(localName = "aadhar")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Aadhar {

    private long aadharNumber;
    private String name;
    private String address;
    private String dob;


}

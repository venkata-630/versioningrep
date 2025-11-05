package com.example.springDemoCode.sprringversioning;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AadharController {


    private final AadharService aadharService;

    public AadharController(AadharService aadharService) {
        this.aadharService = aadharService;
    }

    // ✅ Version 1 - Basic Data
    @GetMapping(value = "/v1/aadhar", produces = {"application/json", "application/xml"})
    public Aadhar getAadharV1() {
        return aadharService.getAadharV1();
    }

    // ✅ Version 2 - Enhanced Data
    @GetMapping(value = "/v2/aadhar", produces = {"application/json", "application/xml"})
    public Aadhar getAadharV2() {
        return aadharService.getAadharV2();
    }

    // ✅ POST - Common for both JSON & XML (auto-detects)
    @PostMapping(value = "/aadhar", consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    public Aadhar registerAadhar(@RequestBody Aadhar aadhar) {
        return aadharService.saveAadhar(aadhar);
    }
}
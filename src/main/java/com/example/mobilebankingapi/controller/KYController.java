package com.example.mobilebankingapi.controller;

import com.example.mobilebankingapi.service.KYCService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kycs")
@RequiredArgsConstructor
public class KYController {
    private final KYCService kycService;

    @PutMapping("/{customerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void verifiedByCustomerId(@PathVariable Integer customerId) {
        kycService.verifyByCustomerId(customerId);
    }
}

package com.shibank.customerdataplatform.controller;

import com.shibank.customerdataplatform.annotations.Tracing;
import com.shibank.customerdataplatform.service.CustomerDataPlatformService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerDataPlatformController {

    @Autowired
    private CustomerDataPlatformService customerDataPlatformService;

    @GetMapping("/")
    public String verify() {
        return customerDataPlatformService.test();
    }
}
